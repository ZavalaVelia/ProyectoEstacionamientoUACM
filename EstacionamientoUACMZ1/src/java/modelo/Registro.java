/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.Timestamp;
import java.util.Date;
/**
 *
 * @author velia
 */
public class Registro {
    
    private int id_registro;
    private int id_vehiculo;
    private int id_espacio;
    private Timestamp fecha_entrada;
    private Timestamp fecha_salida; 
    
    private Vehiculo vehiculo;
    private Espacio espacio;

    public Registro() {
    }

    public Registro(int id_registro, int id_vehiculo, int id_espacio, Timestamp fecha_entrada, Timestamp fecha_salida, Vehiculo vehiculo, Espacio espacio) {
        this.id_registro = id_registro;
        this.id_vehiculo = id_vehiculo;
        this.id_espacio = id_espacio;
        this.fecha_entrada = fecha_entrada;
        this.fecha_salida = fecha_salida;
        this.vehiculo = vehiculo;
        this.espacio = espacio;
    }

    public int getId_registro() {
        return id_registro;
    }

    public void setId_registro(int id_registro) {
        this.id_registro = id_registro;
    }

    public int getId_vehiculo() {
        return id_vehiculo;
    }

    public void setId_vehiculo(int id_vehiculo) {
        this.id_vehiculo = id_vehiculo;
    }

    public int getId_espacio() {
        return id_espacio;
    }

    public void setId_espacio(int id_espacio) {
        this.id_espacio = id_espacio;
    }

    public Timestamp getFecha_entrada() {
        return fecha_entrada;
    }

    public void setFecha_entrada(Timestamp fecha_entrada) {
        this.fecha_entrada = fecha_entrada;
    }

    public Timestamp getFecha_salida() {
        return fecha_salida;
    }

    public void setFecha_salida(Timestamp fecha_salida) {
        this.fecha_salida = fecha_salida;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Espacio getEspacio() {
        return espacio;
    }

    public void setEspacio(Espacio espacio) {
        this.espacio = espacio;
    }
    }

    
