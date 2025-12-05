package com.luan.dao;

import com.luan.model.FinalidadeRequerida;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FinalidadeDAO {

    // Ajuste a URL/credenciais conforme seu BD
    private static final String URL = "jdbc:postgresql://<HOST>:<PORT>/<DB>";
    private static final String USER = "<USUARIO>";
    private static final String PASSWORD = "<SENHA>";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public List<FinalidadeRequerida> listar() {
        List<FinalidadeRequerida> lista = new ArrayList<>();
        String sql = "SELECT id, finalidade, subfinalidade, quantidade, consumo FROM finalidade_requerida";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                FinalidadeRequerida f = new FinalidadeRequerida(
                    rs.getInt("id"),
                    rs.getString("finalidade"),
                    rs.getString("subfinalidade"),
                    rs.getInt("quantidade"),
                    rs.getDouble("consumo")
                );
                lista.add(f);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void salvar(FinalidadeRequerida f) {
        String sql = "INSERT INTO finalidade_requerida(finalidade, subfinalidade, quantidade, consumo, total) VALUES (?, ?, ?, ?, ?)";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, f.getFinalidade());
            ps.setString(2, f.getSubfinalidade());
            ps.setInt(3, f.getQuantidade());
            ps.setDouble(4, f.getConsumo());
            ps.setDouble(5, f.getTotal());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void atualizar(FinalidadeRequerida f) {
        String sql = "UPDATE finalidade_requerida SET finalidade=?, subfinalidade=?, quantidade=?, consumo=?, total=? WHERE id=?";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, f.getFinalidade());
            ps.setString(2, f.getSubfinalidade());
            ps.setInt(3, f.getQuantidade());
            ps.setDouble(4, f.getConsumo());
            ps.setDouble(5, f.getTotal());
            ps.setInt(6, f.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletar(int id) {
        String sql = "DELETE FROM finalidade_requerida WHERE id = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
