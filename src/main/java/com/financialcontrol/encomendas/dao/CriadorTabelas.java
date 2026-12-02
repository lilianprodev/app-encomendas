package com.financialcontrol.encomendas.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CriadorTabelas {

    public static void criar() {
        try (Connection conexao = ConexaoBanco.getConexao();
             Statement comando = conexao.createStatement()) {

            comando.execute("""
                CREATE TABLE IF NOT EXISTS produto (
                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                    nome VARCHAR(100) NOT NULL,
                    preco_custo DECIMAL(12,2) NOT NULL,
                    preco_venda DECIMAL(12,2) NOT NULL,
                    quantidade_estoque INT NOT NULL,
                    estoque_minimo INT NOT NULL
                )
                """);

            comando.execute("""
                CREATE TABLE IF NOT EXISTS cliente (
                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                    nome VARCHAR(100) NOT NULL,
                    telefone VARCHAR(20),
                    endereco VARCHAR(200)
                )
                """);

            comando.execute("""
                CREATE TABLE IF NOT EXISTS encomenda (
                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                    cliente_id BIGINT NOT NULL,
                    data_entrega DATE NOT NULL,
                    forma_pagamento VARCHAR(20) NOT NULL,
                    status VARCHAR(20) NOT NULL,
                    FOREIGN KEY (cliente_id) REFERENCES cliente(id)
                )
                """);

            comando.execute("""
                CREATE TABLE IF NOT EXISTS item_encomenda (
                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                    encomenda_id BIGINT NOT NULL,
                    produto_id BIGINT NOT NULL,
                    quantidade INT NOT NULL,
                    preco_unitario DECIMAL(12,2) NOT NULL,
                    custo_unitario DECIMAL(12,2) NOT NULL,
                    FOREIGN KEY (encomenda_id) REFERENCES encomenda(id),
                    FOREIGN KEY (produto_id) REFERENCES produto(id)
                )
                """);

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao criar as tabelas", e);
        }
    }
}
