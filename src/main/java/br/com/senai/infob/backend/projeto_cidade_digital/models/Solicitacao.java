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

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;


    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private Categoria categoria;


    @ManyToOne
    @JoinColumn(name = "id_setor")
    private Setor setor;

    public Solicitacao() {
    }
    
    public Solicitacao(Integer id, String protocolo, String titulo, String descricao, String endereco, String bairro,
            LocalDateTime dataCriacao, String status, Usuario usuario, Categoria categoria, Setor setor) {
        this.id = id;
        this.protocolo = protocolo;
        this.titulo = titulo;
        this.descricao = descricao;
        this.endereco = endereco;
        this.bairro = bairro;
        this.dataCriacao = dataCriacao;
        this.status = status;
        this.usuario = usuario;
        this.categoria = categoria;
        this.setor = setor;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProtocolo() {
        return protocolo;
    }

    public void setProtocolo(String protocolo) {
        this.protocolo = protocolo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Setor getSetor() {
        return setor;
    }

    public void setSetor(Setor setor) {
        this.setor = setor;
    }

    
}
