package web1.ifs.edu.br.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import web1.ifs.edu.br.entity.Parametro;
import web1.ifs.edu.br.service.ParametroService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/parametros")
public class ParametroController {
    @Autowired
    private ParametroService service;

    @PostMapping
    public Parametro cadastrar(@RequestBody Parametro parametro) { return service.save(parametro); }

    @GetMapping
    public List<Parametro> listarTodos() { return service.listAll(); }

    @GetMapping("/{id}")
    public Optional<Parametro> buscarPorId(@PathVariable Long id) { return service.findById(id); }

    @PutMapping
    public Parametro atualizar(@RequestBody Parametro parametro) { return service.save(parametro); }

    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Long id) { service.delete(id); }

    @GetMapping("/buscar")
    public List<Parametro> buscaParcial(@RequestParam String nome) {
        return service.buscarParteNome(nome);
    }
}