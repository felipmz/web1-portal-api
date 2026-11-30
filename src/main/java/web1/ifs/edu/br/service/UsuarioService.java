package web1.ifs.edu.br.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import web1.ifs.edu.br.entity.Usuario;
import web1.ifs.edu.br.repository.UsuarioRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public Usuario save(Usuario usuario) { return repository.save(usuario); }

    public Optional<Usuario> findById(Integer id) { return repository.findById(id); }

    public List<Usuario> listAll() { return repository.findAll(); }

    public List<Usuario> buscarParteNome(String nome) {
        return repository.findByUsuTxNomeContainingIgnoreCase(nome);
    }

    public void delete(Integer id) { repository.deleteById(id); }
}