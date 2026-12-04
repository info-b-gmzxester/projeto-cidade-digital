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

import br.com.senai.infob.backend.projeto_cidade_digital.models.Setor;
import br.com.senai.infob.backend.projeto_cidade_digital.services.SetorService;

@RestController
@RequestMapping("/setores")
public class SetorController {

    @Autowired
    private SetorService setorService;

    @GetMapping("/contar")
    public Long contar() {
        return setorService.contar();
    }

    @PostMapping("/cadastrar")
    public Setor salvar(@RequestBody Setor setor) {
        return setorService.salvar(setor);
    }

    @GetMapping("/listar")
    public List<Setor> listar() {
        return setorService.listar();
    }

    @GetMapping("/buscar/{id}")
    public Setor buscarPorId(@PathVariable Integer id) {
        return setorService.buscarPorId(id);
    }

    @DeleteMapping("/remover/{id}")
    public void remover(@PathVariable Integer id) {
        setorService.remover(id);
    }

    @PutMapping("/atualizar/{id}")
    public Setor atualizar(
            @PathVariable Integer id,
            @RequestBody Setor setor) {

        return setorService.atualizar(id, setor);
    }
}
