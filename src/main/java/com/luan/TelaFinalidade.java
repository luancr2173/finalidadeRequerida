package com.luan;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;

public class TelaFinalidade {

    private VBox root;
    private ObservableList<FinalidadeRequerida> dados;

    public TelaFinalidade() {
        root = new VBox(15);
        root.setPadding(new Insets(20));

        dados = FXCollections.observableArrayList();

        // Campos
        TextField campoFinalidade = new TextField();
        campoFinalidade.setPromptText("Finalidade");

        TextField campoSub = new TextField();
        campoSub.setPromptText("Subfinalidade");

        TextField campoQtd = new TextField();
        campoQtd.setPromptText("Quantidade");

        TextField campoConsumo = new TextField();
        campoConsumo.setPromptText("Consumo");

        // Tabela
        TableView<FinalidadeRequerida> tabela = new TableView<>(dados);

        TableColumn<FinalidadeRequerida, String> colFinalidade = new TableColumn<>("Finalidade");
        colFinalidade.setCellValueFactory(new PropertyValueFactory<>("finalidade"));

        TableColumn<FinalidadeRequerida, String> colSub = new TableColumn<>("Subfinalidade");
        colSub.setCellValueFactory(new PropertyValueFactory<>("subfinalidade"));

        TableColumn<FinalidadeRequerida, Integer> colQtd = new TableColumn<>("Quantidade");
        colQtd.setCellValueFactory(new PropertyValueFactory<>("quantidade"));

        TableColumn<FinalidadeRequerida, Double> colConsumo = new TableColumn<>("Consumo");
        colConsumo.setCellValueFactory(new PropertyValueFactory<>("consumo"));

        TableColumn<FinalidadeRequerida, Double> colTotal = new TableColumn<>("Total");
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));

        tabela.getColumns().addAll(colFinalidade, colSub, colQtd, colConsumo, colTotal);

        // Botões
        Button btnCadastrar = new Button("Cadastrar");
        Button btnEditar = new Button("Editar");
        Button btnApagar = new Button("Apagar");

        btnCadastrar.setOnAction(e -> {
    FinalidadeRequerida fr = new FinalidadeRequerida(
        campoFinalidade.getText(),
        campoSub.getText(),
        Integer.parseInt(campoQtd.getText()),
        Double.parseDouble(campoConsumo.getText())
    );

    FinalidadeDAO dao = new FinalidadeDAO();
    dao.salvar(fr);

    dados.add(fr);
});


        btnApagar.setOnAction(e -> {
            FinalidadeRequerida selecionado = tabela.getSelectionModel().getSelectedItem();
            if (selecionado != null) dados.remove(selecionado);
        });

        btnEditar.setOnAction(e -> {
            FinalidadeRequerida selecionado = tabela.getSelectionModel().getSelectedItem();
            if (selecionado != null) {
                selecionado.setFinalidade(campoFinalidade.getText());
                selecionado.setSubfinalidade(campoSub.getText());
                selecionado.setQuantidade(Integer.parseInt(campoQtd.getText()));
                selecionado.setConsumo(Double.parseDouble(campoConsumo.getText()));
                tabela.refresh();
            }
        });

        HBox form = new HBox(10, campoFinalidade, campoSub, campoQtd, campoConsumo);
        HBox botoes = new HBox(10, btnCadastrar, btnEditar, btnApagar);

        root.getChildren().addAll(form, botoes, tabela);
    }

    public VBox getRoot() {
        return root;
    }
}
