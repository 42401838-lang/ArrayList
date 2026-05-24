/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 * @author Juana Alexandra Contreras Mendez
 * @author Jorge Armando González Oropeza
 * Clase que representa una habitación del hotel. Guarda información como
 * número, tipo, capacidad, precio, servicios y estado.
 */
public class Reservacion {

    // Nombre o tipo de habitación reservada
    private String nombreHabitacion;

    // Costo de la reservación
    private double costo;

    // Nombre del huésped
    private String nombreHuesped;

    // Fecha de entrada
    private String checkIn;

    // Fecha de salida
    private String checkOut;

    /**
     * Constructor de la reservación.
     */
    public Reservacion(String nombreHabitacion, double costo,
            String nombreHuesped, String checkIn, String checkOut) {
        this.nombreHabitacion = nombreHabitacion;
        this.costo = costo;
        this.nombreHuesped = nombreHuesped;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    // Obtiene el nombre de la habitación
    public String getNombreHabitacion() {
        return nombreHabitacion;
    }

    // Obtiene el costo
    public double getCosto() {
        return costo;
    }

    // Obtiene el nombre del huésped
    public String getNombreHuesped() {
        return nombreHuesped;
    }

    // Obtiene la fecha de entrada
    public String getCheckIn() {
        return checkIn;
    }

    // Obtiene la fecha de salida
    public String getCheckOut() {
        return checkOut;
    }
}
