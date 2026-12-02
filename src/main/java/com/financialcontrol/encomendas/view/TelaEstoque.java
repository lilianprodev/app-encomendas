package com.financialcontrol.encomendas.view;

import com.financialcontrol.encomendas.dao.ProdutoDAO;
import com.financialcontrol.encomendas.model.Produto;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.math.BigDecimal;

public class TelaEstoque extends VBox {

    private final ProdutoDAO dao = new ProdutoDAO();
    private final TableView<Produto> tabela = new TableView<>();

    public TelaEstoque() {
        setPadding(new Insets(10));
        setSpacing(10);

        TableColumn<Produto, String> colNome = new TableColumn<>("Produto");
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));

        TableColumn<Produto, BigDecimal> colCusto = new TableColumn<>("Custo");
        colCusto.setCellValueFactory(new PropertyValueFactory<>("precoCusto"));

        TableColumn<Produto, BigDecimal> colVenda = new TableColumn<>("Venda");
        colVenda.setCellValueFactory(new PropertyValueFactory<>("precoVenda"));

        TableColumn<Produto, Integer> colEstoque = new TableColumn<>("Estoque");
        colEstoque.setCellValueFactory(new PropertyValueFactory<>("quantidadeEstoque"));

        TableColumn<Produto, Integer> colMinimo = new TableColumn<>("Mínimo");
        colMinimo.setCellValueFactory(new PropertyValueFactory<>("estoqueMinimo"));

        tabela.getColumns().addAll(colNome, colCusto, colVenda, colEstoque, colMinimo);
        getChildren().add(tabela);

        atualizarTabela();
    }

    public void atualizarTabela() {
        tabela.setItems(FXCollections.observableArrayList(dao.listarTodos()));
    }
}
