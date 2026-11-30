# Web 1: API do portal

API REST de estudo da disciplina **Programação Web 1** (IFS). Faz o cadastro (CRUD) das tabelas
de um portal de sistemas: **sistemas, menus, métodos, parâmetros e usuários**, no schema
`portal` de um PostgreSQL.

## Tecnologias

- Java 17 e Spring Boot 4.1.1 (Spring MVC, Spring Data JPA, DevTools)
- PostgreSQL 16 em Docker
- Maven (wrapper incluído: `./mvnw`)

## Como rodar

1. Suba o banco:

   ```bash
   docker run -d --name ifs-edu-db \
     -e POSTGRES_DB=ifsedu -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres \
     -p 5432:5432 -v ifs_edu_pgdata:/var/lib/postgresql/data postgres:16

   docker exec -it ifs-edu-db psql -U postgres -d ifsedu -c 'create schema if not exists portal;'
   ```

2. Rode a API:

   ```bash
   ./mvnw spring-boot:run
   ```

   Ela fica em `http://localhost:8080`. O Hibernate cria as tabelas (`ddl-auto=update`).

Para usar outro banco, defina `DB_URL`, `DB_USERNAME` e `DB_PASSWORD`. Sem elas, valem os
valores locais acima (usuário e senha `postgres`, só para desenvolvimento).

O passo a passo completo, com a conexão do IntelliJ ao banco, está em
[TUTORIAL_DOCKER_INTELLIJ.md](TUTORIAL_DOCKER_INTELLIJ.md).

## Rotas

Cada recurso tem as mesmas operações:

| Método | Rota | O que faz |
|---|---|---|
| POST | `/api/<recurso>` | cadastra |
| GET | `/api/<recurso>` | lista todos |
| GET | `/api/<recurso>/{id}` | busca pelo id |
| PUT | `/api/<recurso>` | atualiza |
| DELETE | `/api/<recurso>/{id}` | apaga |
| GET | `/api/<recurso>/buscar?nome=...` | busca parcial pelo nome |

Recursos: `sistemas`, `menus`, `metodos`, `parametros` e `usuarios`.

## Estrutura

```
src/main/java/web1/ifs/edu/br/
  entity/       entidades JPA (tabelas do schema portal)
  repository/   acesso ao banco (Spring Data JPA)
  service/      regras de negócio
  controller/   rotas REST
```

## Licença

MIT. Veja [LICENSE](LICENSE).
