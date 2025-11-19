/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author velia
 */
public class Espacio {
    private int id_espacio;
    private int numero;
    private String estado;
    private String tipo_espacio;

    public Espacio() {
    }

    public Espacio(int id_espacio, int numero, String estado, String tipo_espacio) {
        this.id_espacio = id_espacio;
        this.numero = numero;
        this.estado = estado;
        this.tipo_espacio = tipo_espacio;
    }

    public String getTipo_espacio() {
        return tipo_espacio;
    }

    public void setTipo_espacio(String tipo_espacio) {
        this.tipo_espacio = tipo_espacio;
    }

    public int getId_espacio() {
        return id_espacio;
    }

    public void setId_espacio(int id_espacio) {
        this.id_espacio = id_espacio;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    
}
