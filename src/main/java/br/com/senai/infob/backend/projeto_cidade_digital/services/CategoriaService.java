package br.com.senai.infob.backend.projeto_cidade_digital.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.projeto_cidade_digital.models.Categoria;
import br.com.senai.infob.backend.projeto_cidade_digital.repositories.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public Long contar() {
        return categoriaRepository.count();
    }

    public Categoria salvar(Categoria categoria) {
        categoria.setAtiva(true);
        return categoriaRepository.save(categoria);
    }

    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    public Categoria buscarPorId(Integer id) {
        return categoriaRepository.findById(id).get();
    }

    public void remover(Integer id) {
        categoriaRepository.deleteById(id);
    }

    public Categoria atualizar(Integer id, Categoria categoria) {
        categoria.setId(id);
        return categoriaRepository.save(categoria);
    }
}

