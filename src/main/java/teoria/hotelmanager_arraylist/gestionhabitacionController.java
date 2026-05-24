/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teoria.hotelmanager_arraylist;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import models.Habitacion;

/**
 * @author Juana Alexandra Contreras Mendez
 * @author Jorge Armando González Oropeza Controlador encargado de gestionar las
 * habitaciones. Permite agregar y editar habitaciones del hotel.
 */
public class gestionhabitacionController {

    // Título de la ventana
    @FXML
    private Label lblTitulo;

    // Campo para el número de habitación
    @FXML
    private TextField txtNumero;

    // ComboBox para seleccionar el tipo de habitación
    @FXML
    private ComboBox<String> cmbTipo;

    // Campo para la capacidad
    @FXML
    private TextField txtCapacidad;

    // Campo para el precio
    @FXML
    private TextField txtPrecio;

    // CheckBox para servicio WiFi
    @FXML
    private CheckBox chkWifi;

    // CheckBox para TV
    @FXML
    private CheckBox chkTv;

    // CheckBox para desayuno
    @FXML
    private CheckBox chkDesayuno;

    // Label para mostrar errores
    @FXML
    private Label lblError;

    // Botón guardar
    @FXML
    private Button btnGuardar;

    // Habitación que se editará
    private Habitacion habitacionEditar;

    // Referencia al controlador principal
    private habitacionesController principalController;

    /**
     * Inicializa el ComboBox con los tipos de habitación.
     */
    @FXML
    private void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList(
                "Suite Ejecutiva", "Habitacion Doble", "Suite Presidencial",
                "Individual", "Familiar", "Suite Deluxe"
        ));
    }

    /**
     * Configura la ventana en modo agregar.
     */
    public void setModoAgregar(habitacionesController pc) {
        this.principalController = pc;

        lblTitulo.setText("Nueva Habitacion");
        btnGuardar.setText("Agregar");

        txtNumero.setDisable(false);
    }

    /**
     * Configura la ventana en modo edición.
     */
    public void setModoEditar(Habitacion h, habitacionesController pc) {

        this.habitacionEditar = h;
        this.principalController = pc;

        lblTitulo.setText("Editar Habitacion");
        btnGuardar.setText("Guardar Cambios");

        // Carga los datos de la habitación
        txtNumero.setText(String.valueOf(h.getNumero()));
        txtNumero.setDisable(true);

        cmbTipo.setValue(h.getTipo());
        txtCapacidad.setText(String.valueOf(h.getCapacidad()));
        txtPrecio.setText(String.valueOf((int) h.getPrecio()));

        chkWifi.setSelected(h.isWifi());
        chkTv.setSelected(h.isTv());
        chkDesayuno.setSelected(h.isDesayuno());
    }

    /**
     * Guarda una habitación nueva o editada.
     */
    @FXML
    private void guardar() {

        // Validaciones
        if (txtNumero.getText().trim().isEmpty()) {
            lblError.setText("Ingresa el numero.");
            return;
        }

        if (cmbTipo.getValue() == null) {
            lblError.setText("Selecciona el tipo.");
            return;
        }

        if (txtCapacidad.getText().trim().isEmpty()) {
            lblError.setText("Ingresa la capacidad.");
            return;
        }

        if (txtPrecio.getText().trim().isEmpty()) {
            lblError.setText("Ingresa el precio.");
            return;
        }

        int numero, capacidad;
        double precio;

        // Validar número
        try {
            numero = Integer.parseInt(txtNumero.getText().trim());
        } catch (NumberFormatException e) {
            lblError.setText("El numero debe ser entero.");
            return;
        }

        // Validar capacidad
        try {
            capacidad = Integer.parseInt(txtCapacidad.getText().trim());

            if (capacidad <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {
            lblError.setText("Capacidad invalida.");
            return;
        }

        // Validar precio
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim());

            if (precio <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {
            lblError.setText("Precio invalido.");
            return;
        }

        // Agregar nueva habitación
        if (habitacionEditar == null) {

            // Verifica si el número ya existe
            if (principalController.existeNumero(numero)) {
                lblError.setText("Ya existe una habitacion con ese numero.");
                return;
            }

            principalController.agregarHabitacion(new Habitacion(
                    numero,
                    cmbTipo.getValue(),
                    capacidad,
                    precio,
                    chkWifi.isSelected(),
                    chkTv.isSelected(),
                    chkDesayuno.isSelected()
            ));

        } else {

            // Editar habitación existente
            principalController.editarHabitacion(
                    habitacionEditar,
                    cmbTipo.getValue(),
                    capacidad,
                    precio,
                    chkWifi.isSelected(),
                    chkTv.isSelected(),
                    chkDesayuno.isSelected()
            );
        }

        // Cierra la ventana
        ((Stage) btnGuardar.getScene().getWindow()).close();
    }

    /**
     * Cancela la operación y cierra la ventana.
     */
    @FXML
    private void cancelar() {
        ((Stage) btnGuardar.getScene().getWindow()).close();
    }
}
