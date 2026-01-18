package model;

import java.time.LocalDateTime;

public class Chamado {

    private int id;
    private String titulo;
    private String descricao;
    private String status;
    private int idUsuario;
    private LocalDateTime dataAbertura;

    public Chamado(String titulo, String descricao, int idUsuario) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = "ABERTO";
        this.idUsuario = idUsuario;
        this.dataAbertura = LocalDateTime.now();
    }

    public Chamado() {}

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public LocalDateTime getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(LocalDateTime dataAbertura) {
        this.dataAbertura = dataAbertura;
    }
}
