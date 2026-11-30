package web1.ifs.edu.br.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import web1.ifs.edu.br.entity.Menu;
import web1.ifs.edu.br.repository.MenuRepository;

import java.util.List;
import java.util.Optional;

@Service
public class MenuService {

    @Autowired
    private MenuRepository repository;

    public Menu save(Menu menu) { return repository.save(menu); }

    public Optional<Menu> findById(Integer id) { return repository.findById(id); }

    public List<Menu> listAll() { return repository.findAll(); }

    public List<Menu> buscarParteNome(String nome) {
        return repository.findByMenTxNomeContainingIgnoreCase(nome);
    }

    public void delete(Integer id) { repository.deleteById(id); }
}