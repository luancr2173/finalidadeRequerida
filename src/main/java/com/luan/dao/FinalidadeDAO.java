package com.luan.dao;

import com.luan.Database;
import com.luan.model.FinalidadeRequerida;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class FinalidadeDAO {

    private Connection getConnection() throws SQLException {
        return Database.getConnection();
    }

    public List<FinalidadeRequerida> listar() {
        List<FinalidadeRequerida> lista = new ArrayList<>();
        String sql = "SELECT id, finalidade, subfinalidade, quantidade, consumo, total FROM finalidade_requerida";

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

        } catch (Exception e) {
            // Catch any exception (including RuntimeException from Database.getConnection)
            // so the UI can continue running even if DB is unreachable.
            e.printStackTrace();
        }
        return lista;
    }

    public void salvar(FinalidadeRequerida f) throws SQLException {
        // Note: 'total' is auto-calculated by PostgreSQL, so we don't insert it
        String sql = "INSERT INTO finalidade_requerida(finalidade, subfinalidade, quantidade, consumo) VALUES (?, ?, ?, ?) RETURNING id";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, f.getFinalidade());
            ps.setString(2, f.getSubfinalidade());
            ps.setInt(3, f.getQuantidade());
            ps.setDouble(4, f.getConsumo());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    f.setId(rs.getInt(1));
                }
            }

        }
    }

    public void atualizar(FinalidadeRequerida f) {
        // Note: 'total' is auto-calculated by PostgreSQL, so we don't update it
        String sql = "UPDATE finalidade_requerida SET finalidade=?, subfinalidade=?, quantidade=?, consumo=? WHERE id=?";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, f.getFinalidade());
            ps.setString(2, f.getSubfinalidade());
            ps.setInt(3, f.getQuantidade());
            ps.setDouble(4, f.getConsumo());
            ps.setInt(5, f.getId());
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
