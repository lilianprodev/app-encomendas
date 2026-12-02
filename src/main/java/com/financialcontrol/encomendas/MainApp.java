package com.financialcontrol.encomendas;

import com.financialcontrol.encomendas.dao.CriadorTabelas;
import com.financialcontrol.encomendas.view.TelaEstoque;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;



public class MainApp extends Application {
    @Override
    public void start(Stage janela) {
        CriadorTabelas.criar();
        janela.setTitle("App de Encomendas");
        janela.setScene(new Scene(new TelaEstoque(), 400, 200));
        janela.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}