/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 * Clase que representa una habitación del hotel.
 * @author Juana Alexandra Contreras Mendez
 * @author Jorge Armando González Oropeza
 * Guarda la información básica de cada habitación, como número, tipo,
 * capacidad, precio, servicios y estado.
 */
public class Habitacion {

    // Número de habitación
    private int numero;

    // Tipo de habitación
    private String tipo;

    // Capacidad máxima de personas
    private int capacidad;

    // Precio por noche
    private double precio;

    // Servicios disponibles
    private boolean wifi, tv, desayuno;

    // Estado actual de la habitación
    private String estado;

    /**
     * Constructor de la clase Habitacion.
     */
    public Habitacion(int numero, String tipo, int capacidad,
            double precio, boolean wifi, boolean tv, boolean desayuno) {

        this.numero = numero;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.precio = precio;
        this.wifi = wifi;
        this.tv = tv;
        this.desayuno = desayuno;

        // Estado inicial
        this.estado = "Disponible";
    }

    // Obtiene el número de habitación
    public int getNumero() {
        return numero;
    }

    // Obtiene el tipo de habitación
    public String getTipo() {
        return tipo;
    }

    // Obtiene la capacidad
    public int getCapacidad() {
        return capacidad;
    }

    // Obtiene el precio
    public double getPrecio() {
        return precio;
    }

    // Verifica si tiene WiFi
    public boolean isWifi() {
        return wifi;
    }

    // Verifica si tiene TV
    public boolean isTv() {
        return tv;
    }

    // Verifica si incluye desayuno
    public boolean isDesayuno() {
        return desayuno;
    }

    // Obtiene el estado de la habitación
    public String getEstado() {
        return estado;
    }

    // Cambia el estado
    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Modifica el tipo de habitación
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    // Modifica la capacidad
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    // Modifica el precio
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // Activa o desactiva WiFi
    public void setWifi(boolean wifi) {
        this.wifi = wifi;
    }

    // Activa o desactiva TV
    public void setTv(boolean tv) {
        this.tv = tv;
    }

    // Activa o desactiva desayuno
    public void setDesayuno(boolean desayuno) {
        this.desayuno = desayuno;
    }
}
