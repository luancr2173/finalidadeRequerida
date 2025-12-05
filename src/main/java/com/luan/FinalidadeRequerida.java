package com.luan;

public class FinalidadeRequerida {

    private String finalidade;
    private String subfinalidade;
    private int quantidade;
    private double consumo;
    private double total;

    public FinalidadeRequerida() {}

    public FinalidadeRequerida(String finalidade, String subfinalidade, int quantidade, double consumo) {
        this.finalidade = finalidade;
        this.subfinalidade = subfinalidade;
        this.quantidade = quantidade;
        this.consumo = consumo;
        this.total = quantidade * consumo;
    }

    // Getters e Setters
    public String getFinalidade() {
        return finalidade;
    }

    public void setFinalidade(String finalidade) {
        this.finalidade = finalidade;
    }

    public String getSubfinalidade() {
        return subfinalidade;
    }

    public void setSubfinalidade(String subfinalidade) {
        this.subfinalidade = subfinalidade;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
        atualizarTotal();
    }

    public double getConsumo() {
        return consumo;
    }

    public void setConsumo(double consumo) {
        this.consumo = consumo;
        atualizarTotal();
    }

    public double getTotal() {
        return total;
    }

    private void atualizarTotal() {
        this.total = this.quantidade * this.consumo;
    }

    // Métodos solicitados
    public void cadastrar() {
        System.out.println("Cadastrando finalidade...");
    }

    public void editar() {
        System.out.println("Editando finalidade...");
    }

    public void apagar() {
        System.out.println("Apagando finalidade...");
    }

}
