package web1.ifs.edu.br.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import web1.ifs.edu.br.entity.Usuario;
import web1.ifs.edu.br.service.UsuarioService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService service;

    @PostMapping
    public Usuario cadastrar(@RequestBody Usuario usuario) { return service.save(usuario); }

    @GetMapping
    public List<Usuario> listarTodos() { return service.listAll(); }

    @GetMapping("/{id}")
    public Optional<Usuario> buscarPorId(@PathVariable Integer id) { return service.findById(id); }

    @PutMapping
    public Usuario atualizar(@RequestBody Usuario usuario) { return service.save(usuario); }

    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Integer id) { service.delete(id); }

    @GetMapping("/buscar")
    public List<Usuario> buscaParcial(@RequestParam String nome) {
        return service.buscarParteNome(nome);
    }
}