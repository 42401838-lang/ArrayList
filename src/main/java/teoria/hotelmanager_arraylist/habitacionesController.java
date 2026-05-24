package teoria.hotelmanager_arraylist;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.Habitacion;

/*
 * Controlador principal encargado de mostrar,
 * administrar y reservar habitaciones.
 */
public class habitacionesController implements Initializable {

    @FXML
    private Label lblRol;
    @FXML
    private Label lblDisponibles;
    @FXML
    private Label lblReservados;
    @FXML
    private Label lblOcupadas;
    @FXML
    private Label lblUsuario;
    @FXML
    private Label lblTotalHabitaciones;
    @FXML
    private GridPane gridHabitaciones;
    @FXML
    private ComboBox<String> cmbFiltro;
    @FXML
    private Button btnNuevaHabitacion;
    @FXML
    private TextField txtBuscar;

    // Lista donde se almacenan las habitaciones
    private ArrayList<Habitacion> habitaciones = new ArrayList<>();

    // Rol actual del usuario
    private String rolActual = "cliente";

    // Número buscado en el filtro
    private Integer numeroBuscado = null;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        // Datos iniciales de habitaciones
        habitaciones.add(new Habitacion(101, "Suite Ejecutiva", 2, 150, true, true, true));
        habitaciones.add(new Habitacion(102, "Habitacion Doble", 2, 100, true, true, false));
        habitaciones.add(new Habitacion(201, "Suite Presidencial", 4, 250, true, true, true));
        habitaciones.add(new Habitacion(202, "Individual", 1, 80, true, false, false));
        habitaciones.add(new Habitacion(301, "Familiar", 4, 180, true, true, true));
        habitaciones.add(new Habitacion(302, "Suite Deluxe", 3, 200, true, true, true));

        // Configuración del ComboBox de filtros
        if (cmbFiltro != null) {
            cmbFiltro.getItems().addAll(
                    "Todas", "Disponibles", "Reservadas",
                    "Suite Ejecutiva", "Habitacion Doble", "Suite Presidencial",
                    "Individual", "Familiar", "Suite Deluxe"
            );

            cmbFiltro.setValue("Todas");

            // Actualiza las tarjetas al cambiar el filtro
            cmbFiltro.setOnAction(e -> actualizarTarjetas());
        }

        actualizarTarjetas();
    }

    /*
     * Configura el usuario actual y el rol.
     */
    public void setUsuario(String nombre) {

        lblUsuario.setText(nombre);

        boolean esAdmin = nombre.equals("admin");

        rolActual = esAdmin ? "admin" : "cliente";

        lblRol.setText(esAdmin ? "Administrador" : "Cliente");

        // Muestra el botón solo para administradores
        if (btnNuevaHabitacion != null) {
            btnNuevaHabitacion.setVisible(esAdmin);
            btnNuevaHabitacion.setManaged(esAdmin);
        }

        actualizarTarjetas();
    }

    /*
     * Agrega una nueva habitación.
     */
    public void agregarHabitacion(Habitacion h) {
        habitaciones.add(h);
        actualizarTarjetas();
    }

    /*
     * Edita los datos de una habitación.
     */
    public void editarHabitacion(Habitacion h, String tipo, int capacidad,
            double precio, boolean wifi, boolean tv, boolean desayuno) {

        h.setTipo(tipo);
        h.setCapacidad(capacidad);
        h.setPrecio(precio);
        h.setWifi(wifi);
        h.setTv(tv);
        h.setDesayuno(desayuno);

        actualizarTarjetas();
    }

    /*
     * Verifica si ya existe una habitación con el número indicado.
     */
    public boolean existeNumero(int numero) {

        for (Habitacion h : habitaciones) {
            if (h.getNumero() == numero) {
                return true;
            }
        }

        return false;
    }

    /*
     * Devuelve la lista de habitaciones filtradas.
     */
    private ArrayList<Habitacion> getHabitacionesFiltradas() {

        // Filtro por número
        if (numeroBuscado != null) {

            ArrayList<Habitacion> resultado = new ArrayList<>();

            for (Habitacion h : habitaciones) {
                if (h.getNumero() == numeroBuscado) {
                    resultado.add(h);
                }
            }

            return resultado;
        }

        String filtro = (cmbFiltro != null && cmbFiltro.getValue() != null)
                ? cmbFiltro.getValue() : "Todas";

        ArrayList<Habitacion> resultado = new ArrayList<>();

        for (Habitacion h : habitaciones) {

            switch (filtro) {

                case "Disponibles":
                    if (h.getEstado().equals("Disponible")) {
                        resultado.add(h);
                    }
                    break;

                case "Reservadas":
                    if (h.getEstado().equals("Reservada")) {
                        resultado.add(h);
                    }
                    break;

                case "Todas":
                    resultado.add(h);
                    break;

                default:
                    if (h.getTipo().equals(filtro)) {
                        resultado.add(h);
                    }
                    break;
            }
        }

        return resultado;
    }

    /*
     * Actualiza todas las tarjetas visuales.
     */
    public void actualizarTarjetas() {

        gridHabitaciones.getChildren().clear();
        gridHabitaciones.getRowConstraints().clear();
        gridHabitaciones.getColumnConstraints().clear();

        // Configuración de columnas
        for (int c = 0; c < 3; c++) {

            ColumnConstraints cc = new ColumnConstraints();

            cc.setPercentWidth(33.33);

            gridHabitaciones.getColumnConstraints().add(cc);
        }

        ArrayList<Habitacion> filtradas = getHabitacionesFiltradas();

        // Genera cada tarjeta
        for (int i = 0; i < filtradas.size(); i++) {

            VBox tarjeta = crearTarjeta(filtradas.get(i));

            gridHabitaciones.add(tarjeta, i % 3, i / 3);
        }

        actualizarEstadisticas();
    }

    /*
     * Crea la tarjeta visual de una habitación.
     */
    private VBox crearTarjeta(Habitacion h) {

        boolean disponible = h.getEstado().equals("Disponible");
        boolean esAdmin = rolActual.equals("admin");

        // Estado de la habitación
        Label badge = new Label(disponible ? "✔ Disponible" : "✖ Reservada");

        badge.setStyle(disponible
                ? "-fx-background-color: #DCFCE7; -fx-text-fill: #15803D; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 5 14; -fx-background-radius: 20;"
                : "-fx-background-color: #FEF3C7; -fx-text-fill: #92400E; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 5 14; -fx-background-radius: 20;");

        AnchorPane.setTopAnchor(badge, 10.0);
        AnchorPane.setLeftAnchor(badge, 10.0);

        // Número decorativo
        Label numeroMarca = new Label(String.valueOf(h.getNumero()));

        numeroMarca.setStyle("-fx-font-size: 65px; -fx-text-fill: rgba(255,255,255,0.35); -fx-font-weight: bold;");

        AnchorPane.setBottomAnchor(numeroMarca, 2.0);
        AnchorPane.setRightAnchor(numeroMarca, 10.0);

        // Encabezado de tarjeta
        AnchorPane header = new AnchorPane(badge, numeroMarca);

        header.setPrefHeight(160);

        header.getStyleClass().add("abitacion");

        // Información principal
        Label lblNumTipo = new Label("Habitación " + h.getNumero());

        lblNumTipo.setStyle("-fx-font-size: 13px; -fx-text-fill: #6B7280;");

        Label lblTipoNombre = new Label(h.getTipo());

        lblTipoNombre.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #111827;");

        // Precio
        Label lblPrecio = new Label("$ " + (int) h.getPrecio());

        lblPrecio.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #4338CA;");

        Label lblPorNoche = new Label("por noche");

        lblPorNoche.setStyle("-fx-font-size: 11px; -fx-text-fill: #9CA3AF;");

        VBox precioBox = new VBox(2, lblPrecio, lblPorNoche);

        precioBox.setAlignment(Pos.CENTER_RIGHT);

        HBox infoRow = new HBox();

        infoRow.setAlignment(Pos.CENTER_LEFT);

        VBox nombreBox = new VBox(2, lblNumTipo, lblTipoNombre);

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        infoRow.getChildren().addAll(nombreBox, spacer, precioBox);

        // Capacidad
        Label lblCap = new Label("👤 Capacidad: " + h.getCapacidad()
                + (h.getCapacidad() == 1 ? " persona" : " personas"));

        lblCap.setStyle("-fx-font-size: 13px; -fx-text-fill: #374151;");

        // Servicios disponibles
        HBox serviciosBox = new HBox(12);

        serviciosBox.setAlignment(Pos.CENTER_LEFT);

        if (h.isWifi()) {
            serviciosBox.getChildren().add(servicioLabel("📶 WiFi"));
        }

        if (h.isTv()) {
            serviciosBox.getChildren().add(servicioLabel("🖥 TV"));
        }

        if (h.isDesayuno()) {
            serviciosBox.getChildren().add(servicioLabel("☕ Desayuno"));
        }

        VBox body = new VBox(10, infoRow, lblCap, serviciosBox);

        body.setPadding(new Insets(14));

        // Botones para administrador
        if (esAdmin) {

            Button btnEditar = new Button("✏ Editar");

            btnEditar.setMaxWidth(Double.MAX_VALUE);
            btnEditar.setPrefHeight(34);

            btnEditar.setStyle("-fx-background-color: #F59E0B; -fx-text-fill: white; -fx-background-radius: 8; -fx-cursor: hand; -fx-font-weight: bold;");

            btnEditar.setOnAction(e -> abrirGestion(h));

            HBox.setHgrow(btnEditar, Priority.ALWAYS);

            Button btnEliminar = new Button("🗑 Eliminar");

            btnEliminar.setMaxWidth(Double.MAX_VALUE);
            btnEliminar.setPrefHeight(34);

            btnEliminar.setStyle("-fx-background-color: #EF4444; -fx-text-fill: white; -fx-background-radius: 8; -fx-cursor: hand; -fx-font-weight: bold;");

            btnEliminar.setOnAction(e -> eliminarHabitacion(h));

            HBox.setHgrow(btnEliminar, Priority.ALWAYS);

            HBox adminBtns = new HBox(8, btnEditar, btnEliminar);

            body.getChildren().add(adminBtns);
        }

        // Botón reservar
        Button btnReservar = new Button(disponible ? "Reservar Ahora" : "✖ Reservada");

        btnReservar.setMaxWidth(Double.MAX_VALUE);
        btnReservar.setPrefHeight(42);

        btnReservar.setDisable(!disponible);

        if (disponible) {
            btnReservar.getStyleClass().add("button1");
        } else {
            btnReservar.setStyle("-fx-background-color: #e5e7eb; -fx-text-fill: #9ca3af; -fx-background-radius: 12;");
        }

        btnReservar.setOnAction(e -> abrirReservacion(h));

        body.getChildren().add(btnReservar);

        // Tarjeta completa
        VBox tarjeta = new VBox(header, body);

        tarjeta.setStyle("-fx-background-color: white; -fx-background-radius: 18; "
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.10), 14, 0, 0, 4);");

        return tarjeta;
    }

    /*
     * Crea etiquetas para los servicios.
     */
    private Label servicioLabel(String texto) {

        Label l = new Label(texto);

        l.setStyle("-fx-font-size: 12px; -fx-text-fill: #6B7280;");

        return l;
    }

    /*
     * Abre la ventana de reservación.
     */
    private void abrirReservacion(Habitacion h) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/teoria/hotelmanager_arraylist/Habitacion-view.fxml"));

            Parent root = loader.load();

            ReservacionController rc = loader.getController();

            rc.setHabitacion(h, this);

            Stage modal = new Stage();

            modal.initModality(Modality.APPLICATION_MODAL);

            modal.setTitle("Reservar Habitacion");

            modal.setScene(new Scene(root));

            modal.setResizable(false);

            modal.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /*
     * Abre la ventana para agregar o editar habitaciones.
     */
    private void abrirGestion(Habitacion h) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/teoria/hotelmanager_arraylist/gestion-habitacion-view.fxml"));

            Parent root = loader.load();

            gestionhabitacionController gc = loader.getController();

            if (h == null) {
                gc.setModoAgregar(this);
            } else {
                gc.setModoEditar(h, this);
            }

            Stage modal = new Stage();

            modal.initModality(Modality.APPLICATION_MODAL);

            modal.setTitle(h == null ? "Nueva Habitacion" : "Editar Habitacion");

            modal.setScene(new Scene(root));

            modal.setResizable(false);

            modal.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /*
     * Elimina una habitación después de confirmación.
     */
    private void eliminarHabitacion(Habitacion h) {

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);

        alerta.setTitle("Eliminar Habitacion");

        alerta.setHeaderText("¿Eliminar habitacion " + h.getNumero() + "?");

        alerta.setContentText("Esta accion no se puede deshacer.");

        alerta.showAndWait().ifPresent(r -> {

            if (r == ButtonType.OK) {

                habitaciones.remove(h);

                actualizarTarjetas();
            }
        });
    }

    /*
     * Actualiza las estadísticas mostradas.
     */
    private void actualizarEstadisticas() {

        int disponibles = 0, reservadas = 0;

        for (Habitacion h : habitaciones) {

            if (h.getEstado().equals("Disponible")) {
                disponibles++;
            } else {
                reservadas++;
            }
        }

        lblTotalHabitaciones.setText(String.valueOf(habitaciones.size()));
        lblDisponibles.setText(String.valueOf(disponibles));
        lblReservados.setText(String.valueOf(reservadas));
        lblOcupadas.setText(String.valueOf(reservadas));
    }

    /*
     * Busca una habitación por número.
     */
    @FXML
    private void buscarHabitacion() {

        if (txtBuscar == null || txtBuscar.getText().trim().isEmpty()) {

            numeroBuscado = null;

            actualizarTarjetas();

            return;
        }

        try {

            numeroBuscado = Integer.parseInt(txtBuscar.getText().trim());

            actualizarTarjetas();

        } catch (NumberFormatException e) {

            Alert a = new Alert(Alert.AlertType.WARNING);

            a.setTitle("Búsqueda");

            a.setHeaderText("Número inválido");

            a.setContentText("Ingresa solo el número de la habitación (ej: 101).");

            a.showAndWait();
        }
    }

    /*
     * Limpia la búsqueda y los filtros.
     */
    @FXML
    private void limpiarBusqueda() {

        numeroBuscado = null;

        if (txtBuscar != null) {
            txtBuscar.clear();
        }

        if (cmbFiltro != null) {
            cmbFiltro.setValue("Todas");
        }

        actualizarTarjetas();
    }

    /*
     * Abre el formulario para agregar habitación.
     */
    @FXML
    private void abrirAgregarHabitacion() {
        abrirGestion(null);
    }

    /*
     * Cierra completamente la aplicación.
     */
    @FXML
    private void cerrarSesion() {
        System.exit(0);
    }
}
