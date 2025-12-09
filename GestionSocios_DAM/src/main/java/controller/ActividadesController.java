package controller;

import dao.ActividadDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Actividad;

import java.sql.SQLException;
import java.util.List;


public class ActividadesController {

    @FXML private TableView<Actividad> tblActividades;
    @FXML private TableColumn<Actividad, Integer> colId;
    @FXML private TableColumn<Actividad, String> colNombre;
    @FXML private TableColumn<Actividad, String> colHorario;
    @FXML private TableColumn<Actividad, Double> colPrecio;

    @FXML private TextField txtNombre;
    @FXML private TextArea txtDescripcion;
    @FXML private TextField txtHorario;
    @FXML private TextField txtPrecio;

    private ObservableList<Actividad> actividades = FXCollections.observableArrayList();
    private ActividadDAO dao = new ActividadDAO();
    private Actividad actividadSeleccionada;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(c -> new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getId()));
        colNombre.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getNombre()));
        colHorario.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getHorario()));
        colPrecio.setCellValueFactory(c -> new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getPrecio()));

        tblActividades.setItems(actividades);

        tblActividades.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            actividadSeleccionada = newSel;
            if (newSel != null) {
                txtNombre.setText(newSel.getNombre());
                txtDescripcion.setText(newSel.getDescripcion());
                txtHorario.setText(newSel.getHorario());
                txtPrecio.setText(String.valueOf(newSel.getPrecio()));
            }
        });

        cargarActividades();
    }

    private void cargarActividades() {
        try {
            List<Actividad> lista = dao.listar();
            actividades.setAll(lista);
        } catch (SQLException e) {
            e.printStackTrace();
            showError("Error cargando actividades", e.getMessage());
        }
    }

    @FXML
    private void nuevaActividad() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            showWarning("El nombre es obligatorio.");
            return;
        }
        double precio;
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim());
        } catch (NumberFormatException e) {
            showWarning("Precio no válido.");
            return;
        }

        Actividad a = new Actividad();
        a.setNombre(nombre);
        a.setDescripcion(txtDescripcion.getText().trim());
        a.setHorario(txtHorario.getText().trim());
        a.setPrecio(precio);

        try {
            dao.insertar(a);
            cargarActividades();
            limpiarFormulario();
            showInfo("Actividad creada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
            showError("Error al insertar actividad", e.getMessage());
        }
    }

    @FXML
    private void editarActividad() {
        if (actividadSeleccionada == null) {
            showWarning("Selecciona una actividad para editar.");
            return;
        }
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            showWarning("El nombre es obligatorio.");
            return;
        }
        double precio;
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim());
        } catch (NumberFormatException e) {
            showWarning("Precio no válido.");
            return;
        }

        actividadSeleccionada.setNombre(nombre);
        actividadSeleccionada.setDescripcion(txtDescripcion.getText().trim());
        actividadSeleccionada.setHorario(txtHorario.getText().trim());
        actividadSeleccionada.setPrecio(precio);

        try {
            dao.actualizar(actividadSeleccionada);
            cargarActividades();
            limpiarFormulario();
            showInfo("Actividad actualizada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
            showError("Error al actualizar actividad", e.getMessage());
        }
    }

    @FXML
    private void eliminarActividad() {
        if (actividadSeleccionada == null) {
            showWarning("Selecciona una actividad para eliminar.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Seguro que deseas eliminar la actividad " + actividadSeleccionada.getNombre() + "?",
                ButtonType.OK, ButtonType.CANCEL);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText(null);
        confirm.showAndWait();

        if (confirm.getResult() == ButtonType.OK) {
            try {
                dao.eliminar(actividadSeleccionada.getId());
                cargarActividades();
                limpiarFormulario();
                showInfo("Actividad eliminada correctamente.");
            } catch (SQLException e) {
                e.printStackTrace();
                showError("Error al eliminar actividad", e.getMessage());
            }
        }
    }

    private void limpiarFormulario() {
        txtNombre.clear();
        txtDescripcion.clear();
        txtHorario.clear();
        txtPrecio.clear();
        tblActividades.getSelectionModel().clearSelection();
        actividadSeleccionada = null;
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
