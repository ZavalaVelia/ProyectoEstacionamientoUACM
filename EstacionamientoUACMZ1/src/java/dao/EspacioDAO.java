package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Espacio;

public class EspacioDAO {

    // Listar todos los espacios
    public List<Espacio> listarTodos() throws Exception {
        List<Espacio> lista = new ArrayList<>();

        String sql = "SELECT * FROM espacio ORDER BY numero";

        try (Connection c = Conexion.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet rs = p.executeQuery()) {

            while (rs.next()) {
                Espacio e = new Espacio();
                e.setId_espacio(rs.getInt("id_espacio"));
                e.setNumero(rs.getInt("numero"));
                e.setEstado(rs.getString("estado"));

                lista.add(e);
            }
        }
        return lista;
    }

    // Marcar como ocupado
    public boolean ocuparEspacio(int id_espacio) throws Exception {
        String sql = "UPDATE espacio SET estado = 'OCUPADO' WHERE id_espacio = ?";

        try (Connection c = Conexion.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id_espacio);
            return p.executeUpdate() == 1;
        }
    }

    // Marcar como libre
    public boolean liberarEspacio(int idEspacio) throws Exception {
        String sql = "UPDATE espacio SET estado = 'LIBRE' WHERE id_espacio = ?";

        try (Connection c = Conexion.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, idEspacio);
            return p.executeUpdate() == 1;
        }
    }
}
