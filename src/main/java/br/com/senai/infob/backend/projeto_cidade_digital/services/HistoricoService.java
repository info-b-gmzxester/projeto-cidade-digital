package br.com.senai.infob.backend.projeto_cidade_digital.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.projeto_cidade_digital.models.Historico;
import br.com.senai.infob.backend.projeto_cidade_digital.repositories.HistoricoRepository;

@Service
public class HistoricoService {

    @Autowired
    private HistoricoRepository historicoRepository;

    public Long contar() {
        return historicoRepository.count();
    }

    public Historico salvar(Historico historico) {

        historico.setDataAlteracao(LocalDateTime.now());

        return historicoRepository.save(historico);
    }

    public List<Historico> listar() {
        return historicoRepository.findAll();
    }

    public Historico buscarPorId(Integer id) {
        return historicoRepository.findById(id).get();
    }

    public List<Historico> listarPorSolicitacao(Integer idSolicitacao) {
        return historicoRepository.findBySolicitacaoId(idSolicitacao);
    }

}

