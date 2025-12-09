package dao;

import model.Socio;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SocioDAO {

    public List<Socio> listarSocios() throws SQLException {
        List<Socio> lista = new ArrayList<>();
        String sql = "SELECT * FROM socios ORDER BY apellidos, nombre";
        try (Connection conn = ConexionBD.getConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Socio s = new Socio(
                        rs.getInt("id_socio"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("dni"),
                        rs.getString("telefono"),
                        rs.getString("email"),
                        rs.getDate("fecha_alta").toLocalDate(),
                        rs.getString("estado")
                );
                lista.add(s);
            }
        }
        return lista;
    }

    public void insertarSocio(Socio socio) throws SQLException {
        String sql = "INSERT INTO socios (nombre, apellidos, dni, telefono, email, fecha_alta, estado) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, socio.getNombre());
            ps.setString(2, socio.getApellidos());
            ps.setString(3, socio.getDni());
            ps.setString(4, socio.getTelefono());
            ps.setString(5, socio.getEmail());
            LocalDate fa = socio.getFechaAlta() != null ? socio.getFechaAlta() : LocalDate.now();
            ps.setDate(6, Date.valueOf(fa));
            ps.setString(7, socio.getEstado() != null ? socio.getEstado() : "Activo");

            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) socio.setId(keys.getInt(1));
            }
        }
    }

    public void actualizarSocio(Socio socio) throws SQLException {
        String sql = "UPDATE socios SET nombre=?, apellidos=?, dni=?, telefono=?, email=?, estado=? " +
                "WHERE id_socio=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, socio.getNombre());
            ps.setString(2, socio.getApellidos());
            ps.setString(3, socio.getDni());
            ps.setString(4, socio.getTelefono());
            ps.setString(5, socio.getEmail());
            ps.setString(6, socio.getEstado());
            ps.setInt(7, socio.getId());

            ps.executeUpdate();
        }
    }

    public void eliminarSocio(int idSocio) throws SQLException {
        String sql = "DELETE FROM socios WHERE id_socio=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSocio);
            ps.executeUpdate();
        }
    }
}
