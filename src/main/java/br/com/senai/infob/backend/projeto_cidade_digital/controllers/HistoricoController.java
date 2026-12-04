package br.com.senai.infob.backend.projeto_cidade_digital.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.infob.backend.projeto_cidade_digital.models.Historico;
import br.com.senai.infob.backend.projeto_cidade_digital.services.HistoricoService;

@RestController
@RequestMapping("/historicos")
public class HistoricoController {

    @Autowired
    private HistoricoService historicoService;

    @GetMapping("/contar")
    public Long contar() {
        return historicoService.contar();
    }

    @PostMapping("/cadastrar")
    public Historico salvar(@RequestBody Historico historico) {
        return historicoService.salvar(historico);
    }

    @GetMapping("/listar")
    public List<Historico> listar() {
        return historicoService.listar();
    }

    @GetMapping("/buscar/{id}")
    public Historico buscarPorId(@PathVariable Integer id) {
        return historicoService.buscarPorId(id);
    }

    @GetMapping("/ListarPorSolicitacao/{id}")
    public List<Historico> listarPorSolicitacao(@PathVariable Integer id) {
        return historicoService.listarPorSolicitacao(id);
    }

}
