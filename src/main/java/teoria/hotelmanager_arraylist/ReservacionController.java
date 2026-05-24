package teoria.hotelmanager_arraylist;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.Habitacion;
import models.Reservacion;

/**
 * @author Juana Alexandra Contreras Mendez
 * @author Jorge Armando González Oropeza
 * Controlador encargado de gestionar las reservaciones. Permite registrar una
 * nueva reservación y validar los datos.
 */
public class ReservacionController {

    // Label donde se muestra la habitación seleccionada
    @FXML
    private Label lblHabitacion;

    // Label donde se muestra el precio
    @FXML
    private Label lblPrecio;

    // Campo para ingresar el nombre del huésped
    @FXML
    private TextField txtHuesped;

    // Selector de fecha Check-In
    @FXML
    private DatePicker dpCheckIn;

    // Selector de fecha Check-Out
    @FXML
    private DatePicker dpCheckOut;

    // Label para mostrar mensajes de error
    @FXML
    private Label lblError;

    // Habitación seleccionada
    private Habitacion habitacion;

    // Referencia al controlador principal
    private habitacionesController principalController;

    /**
     * Recibe la habitación seleccionada y el controlador principal.
     */
    public void setHabitacion(Habitacion h, habitacionesController pc) {
        this.habitacion = h;
        this.principalController = pc;

        // Muestra información de la habitación
        lblHabitacion.setText(h.getNumero() + " - " + h.getTipo());
        lblPrecio.setText(h.getPrecio() + " por noche");
    }

    /**
     * Confirma la reservación validando los datos ingresados.
     */
    @FXML
    private void confirmarReservacion() {

        // Validar nombre del huésped
        if (txtHuesped.getText().trim().isEmpty()) {
            lblError.setText("Ingresa el nombre del huesped.");
            return;
        }

        // Validar fecha de entrada
        if (dpCheckIn.getValue() == null) {
            lblError.setText("Selecciona la fecha de Check-In.");
            return;
        }

        // Validar fecha de salida
        if (dpCheckOut.getValue() == null) {
            lblError.setText("Selecciona la fecha de Check-Out.");
            return;
        }

        // Validar que Check-Out sea después del Check-In
        if (!dpCheckOut.getValue().isAfter(dpCheckIn.getValue())) {
            lblError.setText("Check-Out debe ser posterior al Check-In.");
            return;
        }

        // Crear nueva reservación
        Reservacion r = new Reservacion(
                habitacion.getTipo(),
                habitacion.getPrecio(),
                txtHuesped.getText().trim(),
                dpCheckIn.getValue().toString(),
                dpCheckOut.getValue().toString()
        );

        // Cambiar estado de la habitación
        habitacion.setEstado("Reservada");

        // Actualizar tarjetas en pantalla
        principalController.actualizarTarjetas();

        // Cerrar ventana
        ((Stage) txtHuesped.getScene().getWindow()).close();
    }

    /**
     * Cancela la reservación y cierra la ventana.
     */
    @FXML
    private void cancelar() {
        ((Stage) txtHuesped.getScene().getWindow()).close();
    }
}
