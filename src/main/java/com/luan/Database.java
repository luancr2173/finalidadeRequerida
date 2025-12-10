package com.luan;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {

    // Nova URL corrigida e sem channelBinding=require
    private static final String DEFAULT_URL =
            "jdbc:postgresql://ep-sparkling-lab-ac8bvk3r-pooler.sa-east-1.aws.neon.tech/neondb?sslmode=require";

    private static final String DEFAULT_USER = "neondb_owner";
    private static final String DEFAULT_PASSWORD = "npg_aIfK4ozhu0rM";

    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    static {
        String envUrl = System.getenv("DB_URL");
        String envUser = System.getenv("DB_USER");
        String envPassword = System.getenv("DB_PASSWORD");

        String url = envUrl != null && !envUrl.isBlank() ? envUrl : DEFAULT_URL;

        // Garante sslmode=require se não estiver presente
        if (!url.contains("sslmode=")) {
            if (url.contains("?")) url += "&sslmode=require";
            else url += "?sslmode=require";
        }

        URL = url;
        USER = envUser != null && !envUser.isBlank() ? envUser : DEFAULT_USER;
        PASSWORD = envPassword != null && !envPassword.isBlank() ? envPassword : DEFAULT_PASSWORD;
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (Exception e) {

            Throwable cause = e;
            while (cause != null) {
                if (cause instanceof java.net.UnknownHostException ||
                        cause instanceof java.net.ConnectException) {

                    String msg =
                            "Erro de conexão: Banco de dados inacessível.\n" +
                            "Verifique sua internet ou a URL do banco.";

                    e.printStackTrace();
                    throw new RuntimeException(msg, e);
                }
                cause = cause.getCause();
            }

            e.printStackTrace();
            throw new RuntimeException("Erro ao conectar ao banco: " + e.getMessage(), e);
        }
    }
}
