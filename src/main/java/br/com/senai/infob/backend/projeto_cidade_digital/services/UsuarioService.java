package br.com.senai.infob.backend.projeto_cidade_digital.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.projeto_cidade_digital.models.Usuario;
import br.com.senai.infob.backend.projeto_cidade_digital.repositories.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Long contar() {
        return usuarioRepository.count();
    }

    public Usuario salvar(Usuario usuario) {

        usuario.setPerfil("CIDADAO");
        usuario.setAtivo(true);

        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Integer id) {
        return usuarioRepository.findById(id).get();
    }

    public void remover(Integer id) {
        usuarioRepository.deleteById(id);
    }

    public Usuario atualizar(Integer id, Usuario usuario) {

        usuario.setId(id);

        return usuarioRepository.save(usuario);
    }
}

