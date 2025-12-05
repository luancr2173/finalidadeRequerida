package com.luan;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {

    private static final String URL = "jdbc:postgresql://db.<SEU-PROJETO>.supabase.co:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "<SUA_SENHA_DO_SUPABASE>";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erro ao conectar ao banco!");
        }
    }
}
