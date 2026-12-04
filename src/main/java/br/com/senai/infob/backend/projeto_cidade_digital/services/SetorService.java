package br.com.senai.infob.backend.projeto_cidade_digital.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.projeto_cidade_digital.models.Setor;
import br.com.senai.infob.backend.projeto_cidade_digital.repositories.SetorRepository;

@Service
public class SetorService {

    @Autowired
    private SetorRepository setorRepository;

    public Long contar() {
        return setorRepository.count();
    }

    public Setor salvar(Setor setor) {
        setor.setAtivo(true);
        return setorRepository.save(setor);
    }

    public List<Setor> listar() {
        return setorRepository.findAll();
    }

    public Setor buscarPorId(Integer id) {
        return setorRepository.findById(id).get();
    }

    public void remover(Integer id) {
        setorRepository.deleteById(id);
    }

    public Setor atualizar(Integer id, Setor setor) {
        setor.setId(id);
        return setorRepository.save(setor);
    }
}

