package br.com.senai.infob.backend.projeto_cidade_digital.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.infob.backend.projeto_cidade_digital.models.Solicitacao;

public interface SolicitacaoRepository extends JpaRepository<Solicitacao, Integer> {


    Solicitacao findByProtocolo(String protocolo);


    List<Solicitacao> findByUsuarioId(Integer idUsuario);


}
