package dao;

import modelo.Vehiculo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO {

    public boolean crear(Vehiculo v) throws Exception {
        String sql = "INSERT INTO vehiculo (id_usuario,placa,marca,color,tipov) VALUES (?,?,?,?,?)";
        try (Connection c = Conexion.getConnection();
             PreparedStatement p = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            p.setInt(1, v.getId_usuario());
            p.setString(2, v.getPlaca());
            p.setString(3, v.getMarca());
            p.setString(4, v.getColor());
            p.setString(5, v.getTipov());
            return p.executeUpdate() == 1;
        }
    }

    public List<Vehiculo> listarTodos(int id_usuario) throws Exception {
        String sql = "SELECT * FROM vehiculo WHERE id_usuario = ?";
        List<Vehiculo> lista = new ArrayList<>();
        try (Connection c = Conexion.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id_usuario);
            try (ResultSet rs = p.executeQuery()) {
                while (rs.next()) {
                    Vehiculo v = new Vehiculo();
                    v.setId_vehiculo(rs.getInt("id_vehiculo"));
                    v.setId_usuario(rs.getInt("id_usuario"));
                    v.setPlaca(rs.getString("placa"));
                    v.setMarca(rs.getString("marca"));
                    v.setColor(rs.getString("color"));
                    v.setTipov(rs.getString("tipov"));
                    lista.add(v);
                }
            }
        }
        return lista;
    }

    public Vehiculo findById(int id_vehiculo) throws Exception {
        String sql = "SELECT * FROM vehiculo WHERE id_vehiculo = ?";
        try (Connection c = Conexion.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id_vehiculo);
            try (ResultSet rs = p.executeQuery()) {
                if (rs.next()) {
                    Vehiculo v = new Vehiculo();
                    v.setId_vehiculo(rs.getInt("id_vehiculo"));
                    v.setId_usuario(rs.getInt("id_usuario"));
                    v.setPlaca(rs.getString("placa"));
                    v.setMarca(rs.getString("marca"));
                    v.setColor(rs.getString("color"));
                    v.setTipov(rs.getString("tipov"));
                    return v;
                }
            }
        }
        return null;
    }
    // Actualizar vehículo por id_vehiculo
public boolean actualizar(Vehiculo v) throws Exception {
    String sql = "UPDATE vehiculo SET placa = ?, marca = ?, color = ?, tipov = ? WHERE id_vehiculo = ?";
    try (Connection c = Conexion.getConnection();
         PreparedStatement p = c.prepareStatement(sql)) {
        p.setString(1, v.getPlaca());
        p.setString(2, v.getMarca());
        p.setString(3, v.getColor());
        p.setString(4, v.getTipov());
        p.setInt(5, v.getId_vehiculo());
        return p.executeUpdate() == 1;
    }
}

// Eliminar vehículo por id_vehiculo
public boolean eliminar(int idVehiculo) throws Exception {
    String sql = "DELETE FROM vehiculo WHERE id_vehiculo = ?";
    try (Connection c = Conexion.getConnection();
         PreparedStatement p = c.prepareStatement(sql)) {
        p.setInt(1, idVehiculo);
        return p.executeUpdate() == 1;
    }
  }

}

