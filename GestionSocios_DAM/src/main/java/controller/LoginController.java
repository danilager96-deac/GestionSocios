package controller;

import dao.UsuarioDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.Usuario;
import util.SecurityUtil;

import java.sql.SQLException;
import java.util.Optional;

public class LoginController {
    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtPassword;

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    private void login() {
        String u = txtUsuario.getText().trim();
        String p = txtPassword.getText();

        if (u.isEmpty() || p.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Campos vacíos", "Introduce usuario y contraseña.");
            return;
        }

        try {
            Optional<Usuario> opt = usuarioDAO.buscarPorNombre(u);
            if (opt.isPresent()) {
                Usuario user = opt.get();
                if (SecurityUtil.verifyPassword(p, user.getHashedPassword())) {
                    Stage stage = (Stage) txtUsuario.getScene().getWindow();
                    Parent root = FXMLLoader.load(getClass().getResource("/view/menu.fxml"));
                    stage.setScene(new Scene(root));
                    stage.setTitle("Socio+ - Panel principal (" + user.getNombreUsuario() + ")");
                } else {
                    showAlert(Alert.AlertType.ERROR, "Acceso denegado", "Contraseña incorrecta.");
                }
            } else {
                showAlert(Alert.AlertType.ERROR, "Acceso denegado", "Usuario no encontrado.");
            }
        } catch (SQLException | java.io.IOException ex) {
            ex.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", ex.getMessage());
        }
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert a = new Alert(type);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
