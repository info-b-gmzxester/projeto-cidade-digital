package br.com.senai.infob.backend.projeto_cidade_digital.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.projeto_cidade_digital.models.Historico;
import br.com.senai.infob.backend.projeto_cidade_digital.models.Setor;
import br.com.senai.infob.backend.projeto_cidade_digital.models.Solicitacao;
import br.com.senai.infob.backend.projeto_cidade_digital.repositories.HistoricoRepository;
import br.com.senai.infob.backend.projeto_cidade_digital.repositories.SetorRepository;
import br.com.senai.infob.backend.projeto_cidade_digital.repositories.SolicitacaoRepository;

@Service
public class SolicitacaoService {

    @Autowired
    private SolicitacaoRepository solicitacaoRepository;

    @Autowired
    private HistoricoRepository historicoRepository;

    @Autowired
    private SetorRepository setorRepository;

    public Long contar() {
        return solicitacaoRepository.count();
    }

    public Solicitacao salvar(Solicitacao solicitacao) {

        solicitacao.setDataCriacao(LocalDateTime.now());
        solicitacao.setStatus("ABERTA");

        solicitacao = solicitacaoRepository.save(solicitacao);

        solicitacao.setProtocolo("SOL-" + solicitacao.getId());

        return solicitacaoRepository.save(solicitacao);
    }

    public List<Solicitacao> listar() {
        return solicitacaoRepository.findAll();
    }

    public Solicitacao buscarPorId(Integer id) {
        return solicitacaoRepository.findById(id).get();
    }

    public void remover(Integer id) {
        solicitacaoRepository.deleteById(id);
    }

    public Solicitacao atualizar(Integer id, Solicitacao solicitacao) {
        solicitacao.setId(id);
        return solicitacaoRepository.save(solicitacao);
    }

    public Solicitacao buscarPorProtocolo(String protocolo) {
        return solicitacaoRepository.findByProtocolo(protocolo);
    }

    public List<Solicitacao> listarPorUsuario(Integer idUsuario) {
        return solicitacaoRepository.findByUsuarioId(idUsuario);
    }

    
    public Solicitacao atualizarStatus(Integer id, String status) {

        Solicitacao solicitacao = solicitacaoRepository.findById(id).get();

        String statusAnterior = solicitacao.getStatus();

        solicitacao.setStatus(status);

        solicitacaoRepository.save(solicitacao);

        Historico historico = new Historico();

        historico.setStatusAnterior(statusAnterior);
        historico.setNovoStatus(status);
        historico.setSolicitacao(solicitacao);
        historico.setDataAlteracao(LocalDateTime.now());

        historicoRepository.save(historico);

        return solicitacao;
    }


    public Solicitacao encaminharParaSetor(Integer id, Integer idSetor) {

        Solicitacao solicitacao = solicitacaoRepository.findById(id).get();

        Setor setor = setorRepository.findById(idSetor).get();

        solicitacao.setSetor(setor);

        return solicitacaoRepository.save(solicitacao);
    }

}
