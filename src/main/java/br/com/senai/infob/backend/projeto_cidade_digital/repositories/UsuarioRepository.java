package br.com.senai.infob.backend.projeto_cidade_digital.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.infob.backend.projeto_cidade_digital.models.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    
}
