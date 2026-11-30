# 🐘 Tutorial — Postgres em Docker + IntelliJ (projeto `ifs.edu.br`)

> Stack local: **Spring Boot 4.1.1 (Java 17)** + **PostgreSQL 16 em Docker**
> Projeto: `ifs.edu.br` (este repositório)

---

## 🔑 Credenciais e chaves (ambiente DEV)

| Chave | Valor |
|---|---|
| **Container** | `ifs-edu-db` |
| **Imagem** | `postgres:16` (16.15) |
| **Host** | `localhost` (ou `127.0.0.1`) |
| **Porta** | `5432` → `5432` |
| **Banco (database)** | `ifsedu` |
| **Usuário** | `postgres` |
| **Senha** | `postgres` |
| **Schema** | `portal` |
| **Tabela** | `portal.sis_sistema` |
| **Volume (dados)** | `ifs_edu_pgdata` → `/var/lib/postgresql/data` |
| **Restart policy** | `unless-stopped` (sobe sozinho quando o Docker inicia) |
| **JDBC URL** | `jdbc:postgresql://localhost:5432/ifsedu` |

> ⚠️ Isso é **ambiente de desenvolvimento** — usuário/senha fracos de propósito. Pra
> produção, troca senha, não expõe a porta e sobe o usuário sem superpoderes.

---

## 1️⃣ Subir o Docker do ifs

```bash
# 1) está no ar?
docker ps --filter name=ifs-edu-db

# 2) subir (é o mesmo comando depois de um reboot, se precisar)
docker start ifs-edu-db

# 3) esperar o Postgres ficar PRONTO (não basta a porta abrir)
docker exec ifs-edu-db pg_isready -U postgres -d ifsedu
# -> /var/run/postgresql:5432 - accepting connections

# 4) conferir schema e tabela
docker exec -it ifs-edu-db psql -U postgres -d ifsedu -c '\dn' -c '\dt portal.*'

# parar
docker stop ifs-edu-db

# logs
docker logs -f ifs-edu-db
```

**Se o container não existir mais** (recriar idêntico ao atual; o volume preserva os dados):

```bash
docker run -d --name ifs-edu-db \
  -e POSTGRES_DB=ifsedu \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -p 5432:5432 \
  -v ifs_edu_pgdata:/var/lib/postgresql/data \
  --restart unless-stopped \
  postgres:16
```

**Schema `portal` existe?** Se o app subir com erro de schema, crie na mão:

```bash
docker exec -it ifs-edu-db psql -U postgres -d ifsedu -c 'create schema if not exists portal;'
```

> A entidade `Sistema` mapeia `@Table(name = "sis_sistema", schema = "portal")`, então o
> schema tem que existir antes do Hibernate criar a tabela (por isso o `docker exec` acima).

---

## 2️⃣ Conectar no IntelliJ IDEA

**Confirmação do seu IDE:** o pacote snap se chama `intellij-idea-community`, mas o build
que está dentro dele é **`IU-262.10968.63` (Ultimate)** e ele já traz o plugin
**Database Tools and SQL** (`com.intellij.database`) embutido — a janela **Database** está
disponível, não precisa instalar nada. (Confira em **Help → About**: build `IU-262.10968.63`.)

### Passo a passo

1. Abra o projeto `ifs.edu.br` no IntelliJ.
2. **View → Tool Windows → Database** (ou clique na aba **Database** na lateral direita).
3. Clique em **`+` → Data Source → PostgreSQL**.
4. Na aba **General**, preencha:

   | Campo | Valor |
   |---|---|
   | Name | `ifsedu@localhost` |
   | Host | `localhost` |
   | Port | `5432` |
   | Authentication | *User & Password* |
   | User | `postgres` |
   | Password | `postgres` |
   | Database | `ifsedu` |

   (A URL fica `jdbc:postgresql://localhost:5432/ifsedu`. Se preferir, cole direto na
   aba **General → URL** e ignore Host/Port.)
5. Marque **Save password** (fica no cofre local do IDE, fora do Git).
6. Clique em **Test Connection** — na primeira vez o IDE baixa o driver JDBC
   `org.postgresql.Driver` (precisa de internet; o download é do próprio IDE, não passa
   pelo Docker).
7. **OK**.
8. Na aba **Schemas** (opcional, deixa a árvore limpa): marque só `portal`.
9. Expanda a árvore: **ifsedu@localhost → ifsedu → schemas → portal → tables → sis_sistema**
   e dê duplo clique pra ver/editar os dados numa grade.
10. Console SQL: clique com o botão direito no datasource → **New → Query Console**:

    ```sql
    select * from portal.sis_sistema;

    insert into portal.sis_sistema (sis_tx_nome, sis_tx_descricao, sis_tx_status)
    values ('SIGAA', 'Sistema academico', 'ATIVO')
    returning sis_nr_id;
    ```

> O `.gitignore` do projeto ignora `.idea/`, então a configuração do datasource (e a
> senha salva) **não vão pro Git**.

---

## 3️⃣ Ligar o app Spring Boot no banco

O `src/main/resources/application.properties` já aponta pro container:

```properties
spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/ifsedu}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:postgres}
spring.jpa.hibernate.ddl-auto=update
```

Sem variáveis de ambiente, ele usa os valores locais acima. Em outro ambiente, defina
`DB_URL`, `DB_USERNAME` e `DB_PASSWORD`.

1. Suba o container (passo 1) **antes** de rodar o app.
2. Rode `src/main/java/web1/ifs/edu/br/Application.java` (botão ▶ da própria classe, ou
   `./mvnw spring-boot:run` no terminal).
3. A API fica em `http://localhost:8080`:

   | Método | Rota |
   |---|---|
   | POST | `/api/sistemas` |
   | GET | `/api/sistemas` |
   | GET | `/api/sistemas/{id}` |
   | PUT | `/api/sistemas` |
   | DELETE | `/api/sistemas/{id}` |
   | GET | `/api/sistemas/buscar?nome=...` |

4. Testando no IntelliJ (Ultimate): **Tools → HTTP Client → Create Request in HTTP Client**,
   ou um arquivo `*.http`:

   ```http
   ### cria
   POST http://localhost:8080/api/sistemas
   Content-Type: application/json

   {"sisTxNome": "SUAP", "sisTxDescricao": "Sistema unificado", "sisTxStatus": "ATIVO"}

   ### lista
   GET http://localhost:8080/api/sistemas
   ```

5. Prova final — o dado tem que aparecer **no banco**, não só na resposta HTTP:

   ```bash
   docker exec -it ifs-edu-db psql -U postgres -d ifsedu \
     -c 'select * from portal.sis_sistema;'
   ```
   ou dê refresh na tabela `sis_sistema` dentro da janela **Database** do IntelliJ.

---

## 4️⃣ Problemas comuns

| Sintoma | Causa / solução |
|---|---|
| `Test Connection` falha com *Connection refused* | Container parado: `docker start ifs-edu-db` e confirme com `pg_isready` |
| `Port 5432 already in use` | Algo já ocupa a porta: `ss -ltnp \| grep 5432` (normalmente é o próprio `ifs-edu-db`) |
| App sobe e quebra no schema | Schema `portal` não existe → comando da seção 1 |
| `docker pull` falha com `lookup ... on [::1]:53: connection refused` | Bug do daemon do snap: resolver velho. `sudo systemctl disable --now docker.service docker.socket` + `sudo snap restart docker` (a imagem `postgres:16` já está local, então o container atual sobe sem pull) |
| Tem dois daemons Docker (`snap` e `deb`) | Veja acima: o **snap** é o que tem os containers; o `deb`/`docker.io` é duplicado e deve ficar desabilitado |
| Quer inspecionar sem cliente instalado | `psql` não existe no host — use `docker exec -it ifs-edu-db psql ...` (como nas seções acima) |

---

## 📎 Observações

- Projeto (`pom.xml`) usa **Java 17**; o SDK do módulo no IDE está em **JDK 25**
  (`.idea/misc.xml`). Funciona, mas se aparecer erro estranho de compilação, alinhe
  **File → Project Structure → Project SDK** com um JDK 17.
- `ifs-edu-db` guarda tudo no volume `ifs_edu_pgdata`: `docker stop`/`docker rm` **não**
  apagam os dados. Pra zerar o banco de verdade seria preciso remover o volume
  (`docker volume rm ifs_edu_pgdata`) — cuidado.
