package com.luan.controller;

import com.luan.dao.FinalidadeDAO;
import com.luan.model.FinalidadeRequerida;
import java.sql.SQLException;
import java.util.List;

public class FinalidadeController {
    private FinalidadeDAO dao;

    public FinalidadeController() {
        this.dao = new FinalidadeDAO();
    }

    public List<FinalidadeRequerida> obterTodas() {
        return dao.listar();
    }

    public void adicionar(String finalidade, String subfinalidade, int quantidade, double consumo) {
        FinalidadeRequerida f = new FinalidadeRequerida(finalidade, subfinalidade, quantidade, consumo);
        try {
            dao.salvar(f);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void atualizar(int id, String finalidade, String subfinalidade, int quantidade, double consumo) {
        FinalidadeRequerida f = new FinalidadeRequerida(id, finalidade, subfinalidade, quantidade, consumo);
        dao.atualizar(f);
    }

    public void deletar(int id) {
        dao.deletar(id);
    }
}
