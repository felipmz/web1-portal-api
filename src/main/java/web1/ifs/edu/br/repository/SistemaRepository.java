package web1.ifs.edu.br.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import web1.ifs.edu.br.entity.Sistema;

import java.util.List;

// herdamos a interface de repostorys do JPA para podermos usar os recursos prontos de manipulação de DB
@Repository
public interface SistemaRepository extends JpaRepository<Sistema, Integer>{

    // Permite a pesquisa por nome vem do JPA
    List<Sistema> findBySisTxNomeContainingIgnoreCase(String nome);
}
