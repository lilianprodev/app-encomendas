package com.financialcontrol.encomendas.dao;

import com.financialcontrol.encomendas.model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public void salvar(Produto produto) {
        String sql = "INSERT INTO produto (nome, preco_custo, preco_venda, "
                + "quantidade_estoque, estoque_minimo) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, produto.getNome());
            comando.setBigDecimal(2, produto.getPrecoCusto());
            comando.setBigDecimal(3, produto.getPrecoVenda());
            comando.setInt(4, produto.getQuantidadeEstoque());
            comando.setInt(5, produto.getEstoqueMinimo());
            comando.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar produto", e);
        }
    }

    public List<Produto> listarTodos() {
        String sql = "SELECT id, nome, preco_custo, preco_venda, "
                + "quantidade_estoque, estoque_minimo FROM produto ORDER BY nome";
        List<Produto> lista = new ArrayList<>();

        try (Connection conexao = ConexaoBanco.getConexao();
             Statement comando = conexao.createStatement();
             ResultSet resultado = comando.executeQuery(sql)) {

            while (resultado.next()) {
                Produto produto = new Produto(
                        resultado.getString("nome"),
                        resultado.getBigDecimal("preco_custo"),
                        resultado.getBigDecimal("preco_venda"),
                        resultado.getInt("quantidade_estoque"),
                        resultado.getInt("estoque_minimo"));
                produto.setId(resultado.getLong("id"));
                lista.add(produto);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos", e);
        }
        return lista;
    }

        public void adicionarEstoque(Long id, int quantidade) {
        String sql = "UPDATE produto SET quantidade_estoque = "
                + "quantidade_estoque + ? WHERE id = ?";

        try (Connection conexao = ConexaoBanco.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, quantidade);
            comando.setLong(2, id);
            comando.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar estoque", e);
        }
    }
}
