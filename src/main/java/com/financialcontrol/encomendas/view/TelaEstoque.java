package com.financialcontrol.encomendas.view;

import com.financialcontrol.encomendas.dao.ProdutoDAO;
import com.financialcontrol.encomendas.model.Produto;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.math.BigDecimal;

public class TelaEstoque extends VBox {

    private final ProdutoDAO dao = new ProdutoDAO();
    private final TableView<Produto> tabela = new TableView<>();

    private final TextField campoRepor = new TextField();
    private final TextField campoNome = new TextField();
    private final TextField campoCusto = new TextField();
    private final TextField campoVenda = new TextField();
    private final TextField campoEstoque = new TextField();
    private final TextField campoMinimo = new TextField();
    private final Label mensagem = new Label();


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

        tabela.setRowFactory(tv -> new TableRow<>() {
        @Override
        protected void updateItem(Produto produto, boolean vazio) {
            super.updateItem(produto, vazio);
                if (vazio || produto == null) {
                    setStyle("");
             } else if (produto.isEstoqueBaixo()) {
                    setStyle("-fx-background-color: #ffd6d6;");
            } else {
                    setStyle("");
        }
    }
});

        campoNome.setPromptText("Nome");
        campoCusto.setPromptText("Custo");
        campoVenda.setPromptText("Venda");
        campoEstoque.setPromptText("Estoque");
        campoMinimo.setPromptText("Mínimo");
        campoNome.setPrefWidth(160);
        campoCusto.setPrefWidth(90);
        campoVenda.setPrefWidth(90);
        campoEstoque.setPrefWidth(90);
        campoMinimo.setPrefWidth(90);

        Button botaoCadastrar = new Button("Cadastrar");
        botaoCadastrar.setOnAction(e -> cadastrar());

        HBox formulario = new HBox(10, campoNome, campoCusto, campoVenda,
                campoEstoque, campoMinimo, botaoCadastrar);

                campoRepor.setPromptText("Qtd a repor");
                campoRepor.setPrefWidth(110);
                Button botaoRepor = new Button("Repor estoque");
                botaoRepor.setOnAction(e -> reporEstoque());
                HBox reposicao = new HBox(10,
                new Label("Selecione um produto na tabela:"), campoRepor, botaoRepor); 

               

        getChildren().addAll(tabela, formulario, reposicao, mensagem);

        atualizarTabela();
    }



    private void cadastrar() {
        try {
            String nome = campoNome.getText().trim();
            if (nome.isEmpty()) {
                mensagem.setText("Informe o nome do produto.");
                return;
            }
            BigDecimal custo = new BigDecimal(campoCusto.getText().trim().replace(",", "."));
            BigDecimal venda = new BigDecimal(campoVenda.getText().trim().replace(",", "."));
            int estoque = Integer.parseInt(campoEstoque.getText().trim());
            int minimo = Integer.parseInt(campoMinimo.getText().trim());

            dao.salvar(new Produto(nome, custo, venda, estoque, minimo));

            limparCampos();
            atualizarTabela();
            mensagem.setText("Produto cadastrado!");
        } catch (NumberFormatException e) {
            mensagem.setText("Confira os números. Use só dígitos, com vírgula ou ponto nos preços.");
        }
    }

    private void reporEstoque() {
    Produto selecionado = tabela.getSelectionModel().getSelectedItem();
    if (selecionado == null) {
        mensagem.setText("Selecione um produto na tabela.");
        return;
    }
    try {
        int quantidade = Integer.parseInt(campoRepor.getText().trim());
        if (quantidade <= 0) {
            mensagem.setText("Informe uma quantidade maior que zero.");
            return;
        }
        dao.adicionarEstoque(selecionado.getId(), quantidade);
        campoRepor.clear();
        atualizarTabela();
        mensagem.setText("Estoque de " + selecionado.getNome() + " atualizado!");
    } catch (NumberFormatException e) {
        mensagem.setText("Informe a quantidade só com números.");
    }
}

    private void limparCampos() {
        campoNome.clear();
        campoCusto.clear();
        campoVenda.clear();
        campoEstoque.clear();
        campoMinimo.clear();
    }

    public void atualizarTabela() {
        tabela.setItems(FXCollections.observableArrayList(dao.listarTodos()));
    }
}