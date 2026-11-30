package web1.ifs.edu.br.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import web1.ifs.edu.br.entity.Metodo;
import web1.ifs.edu.br.service.MetodoService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/metodos")
public class MetodoController {
    @Autowired
    private MetodoService service;

    @PostMapping
    public Metodo cadastrar(@RequestBody Metodo metodo) { return service.save(metodo); }

    @GetMapping
    public List<Metodo> listarTodos() { return service.listAll(); }

    @GetMapping("/{id}")
    public Optional<Metodo> buscarPorId(@PathVariable Integer id) { return service.findById(id); }

    @PutMapping
    public Metodo atualizar(@RequestBody Metodo metodo) { return service.save(metodo); }

    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Integer id) { service.delete(id); }

    @GetMapping("/buscar")
    public List<Metodo> buscaParcial(@RequestParam String nome) {
        return service.buscarParteNome(nome);
    }
}