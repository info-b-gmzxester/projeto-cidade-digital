package br.com.senai.infob.backend.projeto_cidade_digital.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.infob.backend.projeto_cidade_digital.models.Historico;

public interface HistoricoRepository extends JpaRepository<Historico, Integer> {


    List<Historico> findBySolicitacaoId(Integer idSolicitacao);


}