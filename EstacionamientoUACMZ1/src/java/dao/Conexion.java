package dao;

import java.sql.Connection;
import java.sql.DriverManager; 

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/estacionamientozavala?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = ""; // cambia si tu MySQL tiene contraseña

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
