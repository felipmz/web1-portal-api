package web1.ifs.edu.br.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import web1.ifs.edu.br.entity.Metodo;
import web1.ifs.edu.br.repository.MetodoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class MetodoService {

    @Autowired
    private MetodoRepository repository;

    public Metodo save(Metodo metodo) { return repository.save(metodo); }

    public Optional<Metodo> findById(Integer id) { return repository.findById(id); }

    public List<Metodo> listAll() { return repository.findAll(); }

    public List<Metodo> buscarParteNome(String nome) {
        return repository.findByMetTxMetodoContainingIgnoreCase(nome);
    }

    public void delete(Integer id) { repository.deleteById(id); }
}