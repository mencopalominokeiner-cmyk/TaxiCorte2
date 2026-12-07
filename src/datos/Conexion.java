package datos;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Conexion a la base de datos SQLite TaxiCorte2.db.
 * Busca el archivo en la carpeta Data, tanto al correr desde NetBeans
 * (carpeta del proyecto) como al correr el .jar desde la carpeta dist.
 */
public class Conexion {

    private static final String ARCHIVO = "TaxiCorte2.db";

    public static Connection getConexion() throws SQLException {
        Connection con = DriverManager.getConnection("jdbc:sqlite:" + buscarBaseDatos());
        try (Statement st = con.createStatement()) {
            // Activa las llaves foraneas (relacion propietario - vehiculo)
            st.execute("PRAGMA foreign_keys = ON");
        }
        return con;
    }

    private static String buscarBaseDatos() throws SQLException {
        File carpetaJar = null;
        try {
            carpetaJar = new File(Conexion.class.getProtectionDomain()
                    .getCodeSource().getLocation().toURI()).getParentFile();
        } catch (Exception e) {
            // si no se puede ubicar el jar, se usa solo la carpeta actual
        }
        File[] candidatos = {
            new File("Data", ARCHIVO),
            carpetaJar == null ? null : new File(carpetaJar, "Data/" + ARCHIVO),
            carpetaJar == null ? null : new File(carpetaJar, "../Data/" + ARCHIVO)
        };
        for (File f : candidatos) {
            if (f != null && f.isFile()) {
                return f.getAbsolutePath();
            }
        }
        throw new SQLException("No se encontro la base de datos Data/" + ARCHIVO);
    }
}
