package dao;

import model.Usuario;
import java.sql.*;
import java.util.Optional;

public class UsuarioDAO {
    public Optional<Usuario> buscarPorNombre(String nombreUsuario) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE nombre_usuario=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombreUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario(
                            rs.getInt("id_usuario"),
                            rs.getString("nombre_usuario"),
                            rs.getString("contraseña"),
                            rs.getString("rol")
                    );
                    return Optional.of(u);
                }
            }
        }
        return Optional.empty();
    }
}
