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

import br.com.senai.infob.backend.projeto_cidade_digital.models.Categoria;
import br.com.senai.infob.backend.projeto_cidade_digital.services.CategoriaService;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping("/contar")
    public Long contar() {
        return categoriaService.contar();
    }

    @PostMapping("/cadastrar")
    public Categoria salvar(@RequestBody Categoria categoria) {
        return categoriaService.salvar(categoria);
    }

    @GetMapping("/listar")
    public List<Categoria> listar() {
        return categoriaService.listar();
    }

    @GetMapping("/buscar/{id}")
    public Categoria buscarPorId(@PathVariable Integer id) {
        return categoriaService.buscarPorId(id);
    }

    @DeleteMapping("/remover/{id}")
    public void remover(@PathVariable Integer id) {
        categoriaService.remover(id);
    }

    @PutMapping("/atualizar/{id}")
    public Categoria atualizar(
            @PathVariable Integer id,
            @RequestBody Categoria categoria) {

        return categoriaService.atualizar(id, categoria);
    }
}

