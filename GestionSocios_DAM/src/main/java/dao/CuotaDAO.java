package dao;

import model.Cuota;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CuotaDAO {

    public List<Cuota> listar() throws SQLException {
        List<Cuota> lista = new ArrayList<>();
        String sql = "SELECT * FROM cuotas ORDER BY fecha DESC";
        try (Connection conn = ConexionBD.getConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Cuota(
                        rs.getInt("id_cuota"),
                        rs.getInt("id_socio"),
                        rs.getDate("fecha").toLocalDate(),
                        rs.getDouble("importe"),
                        rs.getBoolean("pagado")
                ));
            }
        }
        return lista;
    }

    public void insertar(Cuota c) throws SQLException {
        String sql = "INSERT INTO cuotas (id_socio, fecha, importe, pagado) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, c.getSocioId());
            LocalDate f = c.getFecha() != null ? c.getFecha() : LocalDate.now();
            ps.setDate(2, Date.valueOf(f));
            ps.setDouble(3, c.getImporte());
            ps.setBoolean(4, c.isPagado());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) c.setId(rs.getInt(1));
            }
        }
    }

    public void actualizar(Cuota c) throws SQLException {
        String sql = "UPDATE cuotas SET id_socio=?, fecha=?, importe=?, pagado=? WHERE id_cuota=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, c.getSocioId());
            ps.setDate(2, Date.valueOf(c.getFecha()));
            ps.setDouble(3, c.getImporte());
            ps.setBoolean(4, c.isPagado());
            ps.setInt(5, c.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM cuotas WHERE id_cuota=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public void marcarPagado(int id) throws SQLException {
        String sql = "UPDATE cuotas SET pagado=1 WHERE id_cuota=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
