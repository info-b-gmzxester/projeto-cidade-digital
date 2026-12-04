package br.com.senai.infob.backend.projeto_cidade_digital.models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name="historico")
public class Historico {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)

    @Column (name="id")
    private Integer id;

    @Column (name="statusAnterior")
    private String statusAnterior;

    @Column (name="novoStatus")
    private String novoStatus;

    @Column (name="observacao")
    private String observacao;

    @Column (name="dataAlteracao")
    private LocalDateTime dataalteracao;

    @ManyToOne
    @JoinColumn(name = "id_solicitacao")
    private Solicitacao solicitacao;


    public Historico(Integer id, String statusAnterior, String novoStatus, String observacao,
            LocalDateTime dataalteracao, Solicitacao solicitacao) {
        this.id = id;
        this.statusAnterior = statusAnterior;
        this.novoStatus = novoStatus;
        this.observacao = observacao;
        this.dataalteracao = dataalteracao;
        this.solicitacao = solicitacao;
    }

    public Integer getId() {
        return id;
    }


    public void setId(Integer id) {
        this.id = id;
    }


    public String getStatusAnterior() {
        return statusAnterior;
    }


    public void setStatusAnterior(String statusAnterior) {
        this.statusAnterior = statusAnterior;
    }


    public String getNovoStatus() {
        return novoStatus;
    }


    public void setNovoStatus(String novoStatus) {
        this.novoStatus = novoStatus;
    }


    public String getObservacao() {
        return observacao;
    }


    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }


    public LocalDateTime getDataalteracao() {
        return dataalteracao;
    }


    public void setDataalteracao(LocalDateTime dataalteracao) {
        this.dataalteracao = dataalteracao;
    }


    public Solicitacao getSolicitacao() {
        return solicitacao;
    }


    public void setSolicitacao(Solicitacao solicitacao) {
        this.solicitacao = solicitacao;
    }

    
}
