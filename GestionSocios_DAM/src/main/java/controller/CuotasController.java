package controller;

import dao.CuotaDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Cuota;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class CuotasController {

    @FXML private TableView<Cuota> tblCuotas;
    @FXML private TableColumn<Cuota, Integer> colId;
    @FXML private TableColumn<Cuota, Integer> colSocioId;
    @FXML private TableColumn<Cuota, LocalDate> colFecha;
    @FXML private TableColumn<Cuota, Double> colImporte;
    @FXML private TableColumn<Cuota, Boolean> colPagado;

    @FXML private TextField txtSocioId;
    @FXML private DatePicker dpFecha;
    @FXML private TextField txtImporte;
    @FXML private CheckBox chkPagado;

    private ObservableList<Cuota> cuotas = FXCollections.observableArrayList();
    private CuotaDAO dao = new CuotaDAO();
    private Cuota cuotaSeleccionada;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(c -> new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getId()));
        colSocioId.setCellValueFactory(c -> new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getSocioId()));
        colFecha.setCellValueFactory(c -> new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getFecha()));
        colImporte.setCellValueFactory(c -> new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getImporte()));
        colPagado.setCellValueFactory(c -> new javafx.beans.property.SimpleObjectProperty<>(c.getValue().isPagado()));

        tblCuotas.setItems(cuotas);

        tblCuotas.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            cuotaSeleccionada = newSel;
            if (newSel != null) {
                txtSocioId.setText(String.valueOf(newSel.getSocioId()));
                dpFecha.setValue(newSel.getFecha());
                txtImporte.setText(String.valueOf(newSel.getImporte()));
                chkPagado.setSelected(newSel.isPagado());
            }
        });

        cargarCuotas();
    }

    private void cargarCuotas() {
        try {
            List<Cuota> lista = dao.listar();
            cuotas.setAll(lista);
        } catch (SQLException e) {
            e.printStackTrace();
            showError("Error cargando cuotas", e.getMessage());
        }
    }

    @FXML
    private void nuevaCuota() {
        int socioId;
        try {
            socioId = Integer.parseInt(txtSocioId.getText().trim());
        } catch (NumberFormatException e) {
            showWarning("Socio ID no válido.");
            return;
        }
        double importe;
        try {
            importe = Double.parseDouble(txtImporte.getText().trim());
        } catch (NumberFormatException e) {
            showWarning("Importe no válido.");
            return;
        }
        LocalDate fecha = dpFecha.getValue() != null ? dpFecha.getValue() : LocalDate.now();

        Cuota c = new Cuota();
        c.setSocioId(socioId);
        c.setFecha(fecha);
        c.setImporte(importe);
        c.setPagado(chkPagado.isSelected());

        try {
            dao.insertar(c);
            cargarCuotas();
            limpiarFormulario();
            showInfo("Cuota creada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
            showError("Error al insertar cuota", e.getMessage());
        }
    }

    @FXML
    private void editarCuota() {
        if (cuotaSeleccionada == null) {
            showWarning("Selecciona una cuota para editar.");
            return;
        }

        int socioId;
        try {
            socioId = Integer.parseInt(txtSocioId.getText().trim());
        } catch (NumberFormatException e) {
            showWarning("Socio ID no válido.");
            return;
        }
        double importe;
        try {
            importe = Double.parseDouble(txtImporte.getText().trim());
        } catch (NumberFormatException e) {
            showWarning("Importe no válido.");
            return;
        }
        LocalDate fecha = dpFecha.getValue() != null ? dpFecha.getValue() : LocalDate.now();

        cuotaSeleccionada.setSocioId(socioId);
        cuotaSeleccionada.setFecha(fecha);
        cuotaSeleccionada.setImporte(importe);
        cuotaSeleccionada.setPagado(chkPagado.isSelected());

        try {
            dao.actualizar(cuotaSeleccionada);
            cargarCuotas();
            limpiarFormulario();
            showInfo("Cuota actualizada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
            showError("Error al actualizar cuota", e.getMessage());
        }
    }

    @FXML
    private void eliminarCuota() {
        if (cuotaSeleccionada == null) {
            showWarning("Selecciona una cuota para eliminar.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Seguro que deseas eliminar la cuota " + cuotaSeleccionada.getId() + "?",
                ButtonType.OK, ButtonType.CANCEL);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText(null);
        confirm.showAndWait();

        if (confirm.getResult() == ButtonType.OK) {
            try {
                dao.eliminar(cuotaSeleccionada.getId());
                cargarCuotas();
                limpiarFormulario();
                showInfo("Cuota eliminada correctamente.");
            } catch (SQLException e) {
                e.printStackTrace();
                showError("Error al eliminar cuota", e.getMessage());
            }
        }
    }

    @FXML
    private void marcarPagado() {
        if (cuotaSeleccionada == null) {
            showWarning("Selecciona una cuota para marcar como pagada.");
            return;
        }
        try {
            dao.marcarPagado(cuotaSeleccionada.getId());
            cargarCuotas();
            limpiarFormulario();
            showInfo("Cuota marcada como pagada.");
        } catch (SQLException e) {
            e.printStackTrace();
            showError("Error al marcar como pagada", e.getMessage());
        }
    }

    private void limpiarFormulario() {
        txtSocioId.clear();
        dpFecha.setValue(null);
        txtImporte.clear();
        chkPagado.setSelected(false);
        tblCuotas.getSelectionModel().clearSelection();
        cuotaSeleccionada = null;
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
