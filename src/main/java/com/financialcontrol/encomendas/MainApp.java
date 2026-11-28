package com.financialcontrol.encomendas;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage janela) {
        janela.setTitle("App de Encomendas");
        janela.setScene(new Scene(new Label("Funcionou!"), 400, 200));
        janela.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}