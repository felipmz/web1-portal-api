package web1.ifs.edu.br.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import web1.ifs.edu.br.entity.Parametro;

import java.util.List;

@Repository
public interface ParametroRepository extends JpaRepository<Parametro, Long> {
    List<Parametro> findByParTxNomeContainingIgnoreCase(String nome);
}