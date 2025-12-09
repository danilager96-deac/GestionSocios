package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class MenuController {

    @FXML private StackPane contentPane;

    @FXML private void abrirSocios() { cargarVista("/view/socios.fxml"); }
    @FXML private void abrirActividades() { cargarVista("/view/actividades.fxml"); }
    @FXML private void abrirCuotas() { cargarVista("/view/cuotas.fxml"); }
    @FXML private void abrirReservas() { cargarVista("/view/reservas.fxml"); }

    @FXML private void cerrarSesion() {
        contentPane.getScene().getWindow().hide();
    }

    private void cargarVista(String recurso) {
        try {
            Node vista = FXMLLoader.load(getClass().getResource(recurso));
            contentPane.getChildren().clear();
            contentPane.getChildren().add(vista);
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "No se pudo cargar la vista: " + recurso).showAndWait();
        }
    }
}
