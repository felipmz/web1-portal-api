package web1.ifs.edu.br.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import web1.ifs.edu.br.entity.Metodo;

import java.util.List;

@Repository
public interface MetodoRepository extends JpaRepository<Metodo, Integer> {
    List<Metodo> findByMetTxMetodoContainingIgnoreCase(String nome);
}