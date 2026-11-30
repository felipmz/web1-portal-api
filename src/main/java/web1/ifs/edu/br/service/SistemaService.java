package web1.ifs.edu.br.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import web1.ifs.edu.br.entity.Sistema;
import web1.ifs.edu.br.repository.SistemaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class SistemaService {

    // cria a instância do meu repositório, e o @autowired gerencia a instância sozinho sem precisar do "new"
    @Autowired
    private SistemaRepository repository;

    public Sistema save(Sistema sistema){
        return repository.save(sistema);
    }

    public Optional<Sistema> findById(Integer id){
        return repository.findById(id);
    }

    public List<Sistema> listAll(){
        return repository.findAll();
    }

    public List<Sistema> buscarParteNome(String nome){
        return repository.findBySisTxNomeContainingIgnoreCase(nome);
    }

    public void delete(Integer id){
        repository.deleteById(id);
    }

}
