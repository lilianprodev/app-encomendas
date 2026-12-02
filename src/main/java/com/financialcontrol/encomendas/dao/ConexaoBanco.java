package com.financialcontrol.encomendas.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {

    private static final String PASTA =
            System.getProperty("user.home").replace("\\", "/") + "/.app-encomendas";

    private static final String URL = "jdbc:h2:file:" + PASTA + "/dados";
    private static final String USUARIO = "sa";
    private static final String SENHA = "";

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
