package br.com.senai.infob.backend.projeto_cidade_digital.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.infob.backend.projeto_cidade_digital.models.Solicitacao;
import br.com.senai.infob.backend.projeto_cidade_digital.services.SolicitacaoService;

@RestController
@RequestMapping("/solicitacoes")
public class SolicitacaoController {

    @Autowired
    private SolicitacaoService solicitacaoService;

    @GetMapping("/contar")
    public Long contar() {
        return solicitacaoService.contar();
    }

    @PostMapping("/cadastrar")
    public Solicitacao salvar(@RequestBody Solicitacao solicitacao) {
        return solicitacaoService.salvar(solicitacao);
    }

    @GetMapping("/listar")
    public List<Solicitacao> listar() {
        return solicitacaoService.listar();
    }

    @GetMapping("/buscar/{id}")
    public Solicitacao buscarPorId(@PathVariable Integer id) {
        return solicitacaoService.buscarPorId(id);
    }

    @DeleteMapping("/remover/{id}")
    public void remover(@PathVariable Integer id) {
        solicitacaoService.remover(id);
    }

    @PutMapping("/atualizar/{id}")
    public Solicitacao atualizar(
            @PathVariable Integer id,
            @RequestBody Solicitacao solicitacao) {

        return solicitacaoService.atualizar(id, solicitacao);
    }

    @GetMapping("/buscarPorProtocolo/{protocolo}")
    public Solicitacao buscarPorProtocolo(@PathVariable String protocolo) {
        return solicitacaoService.buscarPorProtocolo(protocolo);
    }

    @GetMapping("/listarPorUsuario/{id}")
    public List<Solicitacao> listarPorUsuario(@PathVariable Integer id) {
        return solicitacaoService.listarPorUsuario(id);
    }

    @PutMapping("/atualizarStatus/{id}/status")
    public Solicitacao atualizarStatus(
            @PathVariable Integer id,
            @RequestBody String status) {

        return solicitacaoService.atualizarStatus(id, status);
    }

    @PutMapping("/encaminharParaSetor/{id}/setor/{idSetor}")
    public Solicitacao encaminharParaSetor(
            @PathVariable Integer id,
            @PathVariable Integer idSetor) {

        return solicitacaoService.encaminharParaSetor(id, idSetor);
    }

}
