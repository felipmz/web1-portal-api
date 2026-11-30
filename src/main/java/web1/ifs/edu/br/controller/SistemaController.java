package web1.ifs.edu.br.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import web1.ifs.edu.br.entity.Sistema;
import web1.ifs.edu.br.service.SistemaService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/sistemas")
public class SistemaController {
    @Autowired
    private SistemaService service;

    //Métodos de roteamento

    @PostMapping
    public Sistema cadastrar(@RequestBody Sistema sistema){
        return service.save(sistema);
    }

    @GetMapping
    public List<Sistema> listarTodos(){
        return service.listAll();
    }

    @GetMapping("/{id}")
    public Optional<Sistema> buscarPorId(@PathVariable Integer id){
        return service.findById(id);
    }

    @PutMapping
    public Sistema atualizar(@RequestBody Sistema sistema){
        return service.save(sistema);
    }

    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Integer id){
        service.delete(id);
    }

    @GetMapping("/buscar")
    public List<Sistema> BuscaParcial(@RequestParam String nome){
        return service.buscarParteNome(nome);
    }
}
