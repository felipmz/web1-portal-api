package web1.ifs.edu.br.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import web1.ifs.edu.br.entity.Parametro;
import web1.ifs.edu.br.repository.ParametroRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ParametroService {

    @Autowired
    private ParametroRepository repository;

    public Parametro save(Parametro parametro) { return repository.save(parametro); }

    public Optional<Parametro> findById(Long id) { return repository.findById(id); }

    public List<Parametro> listAll() { return repository.findAll(); }

    public List<Parametro> buscarParteNome(String nome) {
        return repository.findByParTxNomeContainingIgnoreCase(nome);
    }

    public void delete(Long id) { repository.deleteById(id); }
}