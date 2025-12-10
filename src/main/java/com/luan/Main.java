package com.luan;

import com.luan.view.TelaFinalidade;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        TelaFinalidade tela = new TelaFinalidade();
        Scene scene = new Scene(tela.getRoot(), 800, 500);

        stage.setTitle("Finalidade Requerida");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
