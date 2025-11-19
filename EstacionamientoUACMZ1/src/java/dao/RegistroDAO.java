package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import modelo.Registro;
import modelo.Vehiculo;
import modelo.Espacio;

public class RegistroDAO {

    // Crear entrada
    public boolean crearEntrada(int id_vehiculo, int id_espacio, Timestamp fecha_entrada ) throws Exception {
        String sql = "INSERT INTO registro (id_vehiculo, id_espacio, fecha_entrada) VALUES (?, ?, NOW())";

        try (Connection c = Conexion.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id_vehiculo);
            p.setInt(2, id_espacio);
            p.setTimestamp(3, fecha_entrada);

            return p.executeUpdate() == 1;
        }
    }

    // Registrar salida
    public boolean cerrarSalida(int id_registro, Timestamp fecha_salida) throws Exception {
        String sql = "UPDATE registro SET fecha_salida = NOW() WHERE id_registro = ?";

        try (Connection c = Conexion.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id_registro);
            p.setTimestamp(3, fecha_salida);

            return p.executeUpdate() == 1;
        }
    }

    // LISTAR REGISTROS COMPLETOS (JOIN con vehiculo y espacio)
    public List<Registro> listarTodos() throws Exception {
        List<Registro> lista = new ArrayList<>();

        String sql = "SELECT * FROM registro ";
                 

        try (Connection c = Conexion.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet rs = p.executeQuery()) {

            while (rs.next()) {

                Registro r = new Registro();
                r.setId_registro(rs.getInt("id_registro"));
                r.setId_vehiculo(rs.getInt("id_vehiculo"));
                r.setId_espacio(rs.getInt("id_espacio"));
                
                r.setFecha_entrada(rs.getTimestamp("fecha_entrada"));
                r.setFecha_salida(rs.getTimestamp("fecha_salida"));

                // Vehículo asociado
                Vehiculo v = new Vehiculo();
                v.setId_vehiculo(rs.getInt("id_vehiculo"));
                v.setPlaca(rs.getString("placa"));
                // si tu Vehiculo tiene setMarca y setColor:
                try { v.setMarca(rs.getString("marca")); } catch (Exception ex) {}
                try { v.setColor(rs.getString("color")); } catch (Exception ex) {}
                r.setVehiculo(v);
                r.setId_vehiculo(v.getId_vehiculo()); // opcional para consistencia

                // Espacio asociado
                Espacio e = new Espacio();
                e.setId_espacio(rs.getInt("id_espacio"));
                try { e.setNumero(rs.getInt("numero")); } catch (Exception ex) {}
                try { e.setEstado(rs.getString("estado")); } catch (Exception ex) {}
                r.setEspacio(e);
                r.setId_espacio(e.getId_espacio()); // opcional

                lista.add(r);
            }
        }

        return lista;
    }
}