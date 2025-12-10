package com.luan.view;

import com.luan.dao.FinalidadeDAO;
import com.luan.model.FinalidadeRequerida;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TelaFinalidade {
    private BorderPane root;
    private TableView<FinalidadeRequerida> tabela;
    private FinalidadeDAO dao;
    // Campos do formulário como atributos para permitir edição
    private TextField txtFinalidade;
    private TextField txtSubfinalidade;
    private TextField txtQuantidade;
    private TextField txtConsumo;
    private Button btnAdicionar;
    private Button btnSalvar;
    private Integer editingId = null;

    public TelaFinalidade() {
        this.dao = new FinalidadeDAO();
        inicializar();
    }

    private void inicializar() {
        root = new BorderPane();
        root.setPadding(new Insets(10));

        // Topo com formulário
        root.setTop(criarFormulario());

        // Centro com tabela
        criarTabela();
        root.setCenter(tabela);

        // Rodapé com botões
        root.setBottom(criarBotoes());
    }

    private VBox criarFormulario() {
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(10));
        vbox.setStyle("-fx-border-color: #cccccc; -fx-border-radius: 5;");

        Label titulo = new Label("Finalidade Requerida");
        titulo.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        HBox linha1 = new HBox(10);
        Label lblFinalidade = new Label("Finalidade:");
        txtFinalidade = new TextField();
        txtFinalidade.setPromptText("Digite a finalidade");
        linha1.getChildren().addAll(lblFinalidade, txtFinalidade);

        HBox linha2 = new HBox(10);
        Label lblSubfinalidade = new Label("Subfinalidade:");
        txtSubfinalidade = new TextField();
        txtSubfinalidade.setPromptText("Digite a subfinalidade");
        linha2.getChildren().addAll(lblSubfinalidade, txtSubfinalidade);

        HBox linha3 = new HBox(10);
        Label lblQuantidade = new Label("Quantidade:");
        txtQuantidade = new TextField();
        txtQuantidade.setPromptText("0");
        Label lblConsumo = new Label("Consumo:");
        txtConsumo = new TextField();
        txtConsumo.setPromptText("0.0");
        linha3.getChildren().addAll(lblQuantidade, txtQuantidade, lblConsumo, txtConsumo);

        HBox linha4 = new HBox(10);
        btnAdicionar = new Button("Adicionar");
        btnAdicionar.setStyle("-fx-padding: 8; -fx-font-size: 12;");
        btnSalvar = new Button("Salvar Alterações");
        btnSalvar.setStyle("-fx-padding: 8; -fx-font-size: 12;");
        btnSalvar.setVisible(false);

        btnAdicionar.setOnAction(e -> {
            try {
                String finalidade = txtFinalidade.getText();
                String subfinalidade = txtSubfinalidade.getText();
                int quantidade = Integer.parseInt(txtQuantidade.getText());
                double consumo = Double.parseDouble(txtConsumo.getText());

                FinalidadeRequerida f = new FinalidadeRequerida(finalidade, subfinalidade, quantidade, consumo);
                try {
                    dao.salvar(f);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    mostrarAlerta("Erro", "Falha ao salvar: " + ex.getMessage());
                    return;
                }

                atualizarTabela();
                limparFormulario();

                mostrarAlerta("Sucesso", "Finalidade adicionada com sucesso!");
            } catch (NumberFormatException ex) {
                mostrarAlerta("Erro", "Quantidade e Consumo devem ser números!");
            }
        });

        btnSalvar.setOnAction(e -> {
            if (editingId == null) {
                mostrarAlerta("Erro", "Nenhum registro selecionado para editar.");
                return;
            }
            try {
                String finalidade = txtFinalidade.getText();
                String subfinalidade = txtSubfinalidade.getText();
                int quantidade = Integer.parseInt(txtQuantidade.getText());
                double consumo = Double.parseDouble(txtConsumo.getText());

                FinalidadeRequerida f = new FinalidadeRequerida(editingId, finalidade, subfinalidade, quantidade, consumo);
                try {
                    dao.atualizar(f);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    mostrarAlerta("Erro", "Falha ao atualizar: " + ex.getMessage());
                    return;
                }

                atualizarTabela();
                limparFormulario();
                editingId = null;
                btnSalvar.setVisible(false);
                btnAdicionar.setVisible(true);
                mostrarAlerta("Sucesso", "Finalidade atualizada com sucesso!");
            } catch (NumberFormatException ex) {
                mostrarAlerta("Erro", "Quantidade e Consumo devem ser números!");
            }
        });

        // Duplo clique na tabela carrega o item no formulário para edição
        tabela = tabela == null ? new TableView<>() : tabela;
        tabela.setOnMouseClicked(ev -> {
            if (ev.getClickCount() == 2) {
                FinalidadeRequerida sel = tabela.getSelectionModel().getSelectedItem();
                if (sel != null) {
                    carregarParaEdicao(sel);
                }
            }
        });

        linha4.getChildren().addAll(btnAdicionar, btnSalvar);

        vbox.getChildren().addAll(titulo, linha1, linha2, linha3, linha4);
        return vbox;
    }

    private void criarTabela() {
        tabela = new TableView<>();

        TableColumn<FinalidadeRequerida, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getId()).asObject());

        TableColumn<FinalidadeRequerida, String> colFinalidade = new TableColumn<>("Finalidade");
        colFinalidade.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getFinalidade()));

        TableColumn<FinalidadeRequerida, String> colSubfinalidade = new TableColumn<>("Subfinalidade");
        colSubfinalidade.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getSubfinalidade()));

        TableColumn<FinalidadeRequerida, Integer> colQuantidade = new TableColumn<>("Quantidade");
        colQuantidade.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getQuantidade()).asObject());

        TableColumn<FinalidadeRequerida, Double> colConsumo = new TableColumn<>("Consumo");
        colConsumo.setCellValueFactory(cellData -> new javafx.beans.property.SimpleDoubleProperty(cellData.getValue().getConsumo()).asObject());

        TableColumn<FinalidadeRequerida, Double> colTotal = new TableColumn<>("Total");
        colTotal.setCellValueFactory(cellData -> new javafx.beans.property.SimpleDoubleProperty(cellData.getValue().getTotal()).asObject());

        @SuppressWarnings("unchecked")
        TableColumn<FinalidadeRequerida, ?>[] colunas = new TableColumn[]{colId, colFinalidade, colSubfinalidade, colQuantidade, colConsumo, colTotal};
        tabela.getColumns().addAll(colunas);

        try {
            atualizarTabela();
        } catch (RuntimeException e) {
            mostrarAlerta("Erro de Conexão", e.getMessage());
        }
    }

    private HBox criarBotoes() {
        HBox hbox = new HBox(10);
        hbox.setPadding(new Insets(10));

        Button btnAtualizar = new Button("Atualizar");
        btnAtualizar.setOnAction(e -> {
            try {
                atualizarTabela();
            } catch (RuntimeException ex) {
                mostrarAlerta("Erro", "Falha ao atualizar: " + ex.getMessage());
            }
        });

        Button btnDeletar = new Button("Deletar");
        btnDeletar.setOnAction(e -> {
            FinalidadeRequerida selecionada = tabela.getSelectionModel().getSelectedItem();
            if (selecionada != null) {
                try {
                    dao.deletar(selecionada.getId());
                    atualizarTabela();
                    mostrarAlerta("Sucesso", "Finalidade deletada com sucesso!");
                } catch (RuntimeException ex) {
                    mostrarAlerta("Erro", "Falha ao deletar: " + ex.getMessage());
                }
            } else {
                mostrarAlerta("Erro", "Selecione uma finalidade para deletar!");
            }
        });

        hbox.getChildren().addAll(btnAtualizar, btnDeletar);
        return hbox;
    }

    private void atualizarTabela() {
        try {
            ObservableList<FinalidadeRequerida> dados = FXCollections.observableArrayList(dao.listar());
            tabela.setItems(dados);
        } catch (RuntimeException e) {
            mostrarAlerta("Erro de Conexão", e.getMessage());
        }
    }

    // Limpa os campos do formulário
    private void limparFormulario() {
        if (txtFinalidade != null) txtFinalidade.clear();
        if (txtSubfinalidade != null) txtSubfinalidade.clear();
        if (txtQuantidade != null) txtQuantidade.clear();
        if (txtConsumo != null) txtConsumo.clear();
    }

    // Carrega um registro no formulário para edição
    private void carregarParaEdicao(FinalidadeRequerida f) {
        if (f == null) return;
        editingId = f.getId();
        txtFinalidade.setText(f.getFinalidade());
        txtSubfinalidade.setText(f.getSubfinalidade());
        txtQuantidade.setText(String.valueOf(f.getQuantidade()));
        txtConsumo.setText(String.valueOf(f.getConsumo()));
        btnSalvar.setVisible(true);
        btnAdicionar.setVisible(false);
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    public BorderPane getRoot() {
        return root;
    }
}
