package datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import modelo.Propietario;

/**
 * Acceso a datos de la tabla propietario (listar, insertar, eliminar).
 */
public class PropietarioDAO {

    /** Carga todos los propietarios de la base de datos en un ARREGLO. */
    public Propietario[] listar() throws SQLException {
        ArrayList<Propietario> lista = new ArrayList<>();
        String sql = "SELECT CODIGO, CEDULA, NOMBRE, DIRECCION, TELEFONO, SEXO, "
                + "PESO, ESTATURA, ESTADO FROM propietario ORDER BY CODIGO";
        try (Connection con = Conexion.getConexion();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Propietario(
                        rs.getInt("CODIGO"),
                        rs.getString("CEDULA"),
                        rs.getString("NOMBRE"),
                        rs.getString("DIRECCION"),
                        rs.getString("TELEFONO"),
                        rs.getString("SEXO"),
                        rs.getDouble("PESO"),
                        rs.getDouble("ESTATURA"),
                        rs.getString("ESTADO")));
            }
        }
        return lista.toArray(new Propietario[0]);
    }

    /** Siguiente codigo disponible (el mayor + 1). */
    public int siguienteCodigo() throws SQLException {
        try (Connection con = Conexion.getConexion();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT IFNULL(MAX(CODIGO), -1) + 1 FROM propietario")) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    /** Nombres de la tabla estado (ACTIVO, SUSPENDIDO) para el combo de estado. */
    public String[] listarEstados() throws SQLException {
        ArrayList<String> estados = new ArrayList<>();
        try (Connection con = Conexion.getConexion();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT NOMBRE FROM estado ORDER BY CODIGO")) {
            while (rs.next()) {
                estados.add(rs.getString(1));
            }
        }
        return estados.toArray(new String[0]);
    }

    public void insertar(Propietario p) throws SQLException {
        String sql = "INSERT INTO propietario (CODIGO, CEDULA, NOMBRE, DIRECCION, TELEFONO, "
                + "SEXO, PESO, ESTATURA, ESTADO) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexion.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getCodigo());
            ps.setString(2, p.getCedula());
            ps.setString(3, p.getNombre());
            ps.setString(4, p.getDireccion());
            ps.setString(5, p.getTelefono());
            ps.setString(6, p.getSexo());
            if (p.getPeso() > 0) {
                ps.setDouble(7, p.getPeso());
            } else {
                ps.setNull(7, Types.REAL);
            }
            if (p.getEstatura() > 0) {
                ps.setDouble(8, p.getEstatura());
            } else {
                ps.setNull(8, Types.REAL);
            }
            ps.setString(9, p.getEstado());
            ps.executeUpdate();
        }
    }

    public void eliminar(int codigo) throws SQLException {
        try (Connection con = Conexion.getConexion();
                PreparedStatement ps = con.prepareStatement("DELETE FROM propietario WHERE CODIGO = ?")) {
            ps.setInt(1, codigo);
            ps.executeUpdate();
        }
    }
}
