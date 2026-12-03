package br.com.senai.infob.backend.projeto_cidade_digital.models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="solicitacao")
public class Solicitacao { 

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)

    @Column (name="id")
    private Integer id;

    @Column (name="protocolo")
    private String protocolo;

    @Column (name="titulo")
    private String titulo;

    @Column (name="descricao")
    private String descricao;

    @Column (name="endereco")
    private String endereco;

    @Column (name="bairro")
    private String bairro;

    @Column (name="dataCriacao")
    private LocalDateTime dataCriacao;

    @Column (name="status")
    private String status;

  




    
}
