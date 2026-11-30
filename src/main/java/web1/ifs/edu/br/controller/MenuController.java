package web1.ifs.edu.br.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import web1.ifs.edu.br.entity.Menu;
import web1.ifs.edu.br.service.MenuService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/menus")
public class MenuController {
    @Autowired
    private MenuService service;

    @PostMapping
    public Menu cadastrar(@RequestBody Menu menu) { return service.save(menu); }

    @GetMapping
    public List<Menu> listarTodos() { return service.listAll(); }

    @GetMapping("/{id}")
    public Optional<Menu> buscarPorId(@PathVariable Integer id) { return service.findById(id); }

    @PutMapping
    public Menu atualizar(@RequestBody Menu menu) { return service.save(menu); }

    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Integer id) { service.delete(id); }

    @GetMapping("/buscar")
    public List<Menu> buscaParcial(@RequestParam String nome) {
        return service.buscarParteNome(nome);
    }
}