package com.example.inkstudio;

public class Agendamento {

    private int id;

    private String data;
    private String horario;
    private String estilo;
    private String descricao;

    public Agendamento() {
    }

    public Agendamento(String data,
                       String horario,
                       String estilo,
                       String descricao) {

        this.data = data;
        this.horario = horario;
        this.estilo = estilo;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getEstilo() {
        return estilo;
    }

    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}