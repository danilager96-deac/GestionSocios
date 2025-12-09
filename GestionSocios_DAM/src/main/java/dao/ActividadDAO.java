package dao;

import model.Actividad;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ActividadDAO {

    public List<Actividad> listar() throws SQLException {
        List<Actividad> lista = new ArrayList<>();
        String sql = "SELECT * FROM actividades ORDER BY nombre";
        try (Connection conn = ConexionBD.getConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Actividad(
                        rs.getInt("id_actividad"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getString("horario"),
                        rs.getDouble("precio")
                ));
            }
        }
        return lista;
    }

    public void insertar(Actividad a) throws SQLException {
        String sql = "INSERT INTO actividades (nombre, descripcion, horario, precio) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getDescripcion());
            ps.setString(3, a.getHorario());
            ps.setDouble(4, a.getPrecio());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) a.setId(rs.getInt(1));
            }
        }
    }

    public void actualizar(Actividad a) throws SQLException {
        String sql = "UPDATE actividades SET nombre=?, descripcion=?, horario=?, precio=? WHERE id_actividad=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getDescripcion());
            ps.setString(3, a.getHorario());
            ps.setDouble(4, a.getPrecio());
            ps.setInt(5, a.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM actividades WHERE id_actividad=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
