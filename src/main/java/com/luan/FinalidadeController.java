package com.luan.model;

public class FinalidadeRequerida {
    private int id;              // se quiser usar id no banco
    private String finalidade;
    private String subfinalidade;
    private int quantidade;
    private double consumo;
    private double total;

    public FinalidadeRequerida() { }

    public FinalidadeRequerida(int id, String finalidade, String subfinalidade, int quantidade, double consumo) {
        this.id = id;
        this.finalidade = finalidade;
        this.subfinalidade = subfinalidade;
        this.quantidade = quantidade;
        this.consumo = consumo;
        this.total = quantidade * consumo;
    }

    public FinalidadeRequerida(String finalidade, String subfinalidade, int quantidade, double consumo) {
        this(0, finalidade, subfinalidade, quantidade, consumo);
    }

    // getters e setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFinalidade() { return finalidade; }
    public void setFinalidade(String finalidade) { this.finalidade = finalidade; }

    public String getSubfinalidade() { return subfinalidade; }
    public void setSubfinalidade(String subfinalidade) { this.subfinalidade = subfinalidade; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
        atualizarTotal();
    }

    public double getConsumo() { return consumo; }
    public void setConsumo(double consumo) {
        this.consumo = consumo;
        atualizarTotal();
    }

    public double getTotal() { return total; }

    private void atualizarTotal() {
        this.total = this.quantidade * this.consumo;
    }
}
