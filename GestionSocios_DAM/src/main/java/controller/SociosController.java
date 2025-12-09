package controller;

import dao.SocioDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Socio;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class SociosController {

    @FXML private TableView<Socio> tblSocios;
    @FXML private TableColumn<Socio, Integer> colId;
    @FXML private TableColumn<Socio, String> colNombre;
    @FXML private TableColumn<Socio, String> colApellidos;
    @FXML private TableColumn<Socio, String> colDni;

    @FXML private TextField txtNombre;
    @FXML private TextField txtApellidos;
    @FXML private TextField txtDni;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtEmail;
    @FXML private ChoiceBox<String> cbEstado;

    private ObservableList<Socio> socios = FXCollections.observableArrayList();
    private SocioDAO dao = new SocioDAO();
    private Socio socioSeleccionado;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(c -> new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getId()));
        colNombre.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getNombre()));
        colApellidos.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getApellidos()));
        colDni.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getDni()));

        tblSocios.setItems(socios);

        cbEstado.getItems().addAll("Activo", "Inactivo");
        cbEstado.setValue("Activo");

        tblSocios.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            socioSeleccionado = newSel;
            if (newSel != null) {
                txtNombre.setText(newSel.getNombre());
                txtApellidos.setText(newSel.getApellidos());
                txtDni.setText(newSel.getDni());
                txtTelefono.setText(newSel.getTelefono());
                txtEmail.setText(newSel.getEmail());
                cbEstado.setValue(newSel.getEstado());
            }
        });

        cargarSocios();
    }

    private void cargarSocios() {
        try {
            List<Socio> lista = dao.listarSocios();
            socios.setAll(lista);
        } catch (SQLException e) {
            e.printStackTrace();
            showError("Error cargando socios", e.getMessage());
        }
    }

    @FXML
    private void nuevoSocio() {
        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String dni = txtDni.getText().trim();

        if (nombre.isEmpty() || dni.isEmpty()) {
            showWarning("Nombre y DNI son obligatorios.");
            return;
        }

        Socio s = new Socio();
        s.setNombre(nombre);
        s.setApellidos(apellidos);
        s.setDni(dni);
        s.setTelefono(txtTelefono.getText().trim());
        s.setEmail(txtEmail.getText().trim());
        s.setEstado(cbEstado.getValue());
        s.setFechaAlta(LocalDate.now());

        try {
            dao.insertarSocio(s);
            cargarSocios();
            limpiarFormulario();
            showInfo("Socio creado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
            showError("Error al insertar socio", e.getMessage());
        }
    }

    @FXML
    private void editarSocio() {
        if (socioSeleccionado == null) {
            showWarning("Selecciona un socio para editar.");
            return;
        }

        socioSeleccionado.setNombre(txtNombre.getText().trim());
        socioSeleccionado.setApellidos(txtApellidos.getText().trim());
        socioSeleccionado.setDni(txtDni.getText().trim());
        socioSeleccionado.setTelefono(txtTelefono.getText().trim());
        socioSeleccionado.setEmail(txtEmail.getText().trim());
        socioSeleccionado.setEstado(cbEstado.getValue());

        try {
            dao.actualizarSocio(socioSeleccionado);
            cargarSocios();
            limpiarFormulario();
            showInfo("Socio actualizado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
            showError("Error al actualizar socio", e.getMessage());
        }
    }

    @FXML
    private void eliminarSocio() {
        if (socioSeleccionado == null) {
            showWarning("Selecciona un socio para eliminar.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Seguro que deseas eliminar al socio " + socioSeleccionado.getNombre() + "?",
                ButtonType.OK, ButtonType.CANCEL);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText(null);
        confirm.showAndWait();

        if (confirm.getResult() == ButtonType.OK) {
            try {
                dao.eliminarSocio(socioSeleccionado.getId());
                cargarSocios();
                limpiarFormulario();
                showInfo("Socio eliminado correctamente.");
            } catch (SQLException e) {
                e.printStackTrace();
                showError("Error al eliminar socio", e.getMessage());
            }
        }
    }

    private void limpiarFormulario() {
        txtNombre.clear();
        txtApellidos.clear();
        txtDni.clear();
        txtTelefono.clear();
        txtEmail.clear();
        cbEstado.setValue("Activo");
        tblSocios.getSelectionModel().clearSelection();
        socioSeleccionado = null;
    }

    private void showError(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setTitle(title);
        a.setHeaderText(null);
        a.showAndWait();
    }

    private void showWarning(String msg) {
        Alert a = new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK);
        a.setTitle("Aviso");
        a.setHeaderText(null);
        a.showAndWait();
    }

    private void showInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setTitle("Información");
        a.setHeaderText(null);
        a.showAndWait();
    }
}
