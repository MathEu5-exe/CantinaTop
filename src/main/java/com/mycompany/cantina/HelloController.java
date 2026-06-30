package com.mycompany.cantina;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private ListView<String> lvPedidos;
    @FXML
    private ListView<String> lvAtendidos;
    @FXML
    private TextField txtNome;
    @FXML
    private Button atenderPedido;
    @FXML
    private Button adicionarPedido;
    @FXML
    private Button limparTudo;

    private ObservableList<String> listaPedidos = FXCollections.observableArrayList();
    private ObservableList<String> listaAtendidos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        lvPedidos.setItems(listaPedidos);
        lvAtendidos.setItems(listaAtendidos);

        String estiloLista = "-fx-background-radius: 8; -fx-border-radius: 8; -fx-border-color: #dcdde1; -fx-border-width: 1.5;";
        lvPedidos.setStyle(estiloLista);
        lvAtendidos.setStyle(estiloLista);

        txtNome.setStyle("-fx-background-radius: 6; -fx-border-radius: 6; -fx-border-color: #cbd5e1; -fx-padding: 6 10;");

        adicionarPedido.setStyle(
                "-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold; " +
                        "-fx-background-radius: 6; -fx-padding: 6 15; -fx-cursor: hand;"
        );

        atenderPedido.setStyle(
                "-fx-background-color: #16a34a; -fx-text-fill: white; -fx-font-weight: bold; " +
                        "-fx-background-radius: 6; -fx-padding: 8 20; -fx-cursor: hand; -fx-font-size: 13px;"
        );

        limparTudo.setStyle(
                "-fx-background-color: #ef4444; -fx-text-fill: white; -fx-font-weight: bold; " +
                        "-fx-background-radius: 6; -fx-padding: 6 12; -fx-cursor: hand;"
        );
    }

    @FXML
    private void adicionarPedido() {
        String nome = txtNome.getText();
        if (!nome.trim().isEmpty()) {
            listaPedidos.add(nome);
            txtNome.clear();
        }
    }

    @FXML
    private void atenderPedido() {
        if (!listaPedidos.isEmpty()) {
            String clienteAtendido = listaPedidos.get(0);
            listaAtendidos.add(clienteAtendido);
            listaPedidos.remove(0);
        }
    }

    @FXML
    private void limparTudo() {
        listaPedidos.clear();
        listaAtendidos.clear();
    }
}