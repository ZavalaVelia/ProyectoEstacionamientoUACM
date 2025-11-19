/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author velia
 */
public class Vehiculo {
    private int id_vehiculo;
    private int id_usuario;
    private String placa;
    private String marca;
    private String color;
    private String tipov;

    public Vehiculo() {
    }

    public Vehiculo(int id_vehiculo, int id_usuario, String placa, String marca, String color, String tipov) {
        this.id_vehiculo = id_vehiculo;
        this.id_usuario = id_usuario;
        this.placa = placa;
        this.marca = marca;
        this.color = color;
        this.tipov = tipov;
    }

    public String getTipov() {
        return tipov;
    }

    public void setTipov(String tipov) {
        this.tipov = tipov;
    }

    public int getId_vehiculo() {
        return id_vehiculo;
    }

    public void setId_vehiculo(int id_vehiculo) {
        this.id_vehiculo = id_vehiculo;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
    
    
}
