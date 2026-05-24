package teoria.hotelmanager_arraylist;

import java.io.IOException;
import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import models.Usuario;

/*
 * Controlador encargado del inicio de sesión
 * de los usuarios del sistema.
 */
public class loginController {

    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private Label lblError;

    // Lista de usuarios registrados
    private ArrayList<Usuario> usuarios = new ArrayList<>();

    /*
     * Método que se ejecuta al iniciar la ventana.
     * Agrega usuarios y limpia mensajes de error.
     */
    @FXML
    private void initialize() {

        // Usuarios de prueba
        usuarios.add(new Usuario("admin", "admin123"));
        usuarios.add(new Usuario("cliente", "cliente123"));
        usuarios.add(new Usuario("usuario", "user123"));

        // Limpia el mensaje de error
        lblError.setText("");

        // Limpia el error cuando el usuario escribe
        txtUsuario.textProperty().addListener((obs, o, n) -> lblError.setText(""));
        txtPassword.textProperty().addListener((obs, o, n) -> lblError.setText(""));
    }

    /*
     * Valida el inicio de sesión y abre
     * la ventana principal del sistema.
     */
    @FXML
    private void onAbrirLoginClick() throws IOException {

        String usuario = txtUsuario.getText().trim();
        String password = txtPassword.getText().trim();

        // Validación de campos vacíos
        if (usuario.isEmpty()) {
            lblError.setText("Ingresa tu usuario.");
            return;
        }

        if (password.isEmpty()) {
            lblError.setText("Ingresa tu contrasena.");
            return;
        }

        // Recorre la lista de usuarios
        for (Usuario u : usuarios) {

            // Verifica usuario y contraseña
            if (u.validarUsuario(usuario, password)) {

                FXMLLoader loader = new FXMLLoader(
                        App.class.getResource("/teoria/hotelmanager_arraylist/reservar-view.fxml"));

                Parent root = loader.load();

                // Obtiene el controlador principal
                habitacionesController hc = loader.getController();

                // Envía el usuario al sistema
                hc.setUsuario(usuario);

                // Cambia la vista actual
                App.getScene().setRoot(root);

                // Maximiza la ventana
                App.getStage().setMaximized(true);

                return;
            }
        }

        // Mensaje de error si las credenciales son incorrectas
        lblError.setText("Usuario o contrasena incorrectos.");
        lblError.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");

        // Limpia la contraseña
        txtPassword.clear();

        // Regresa el foco al campo contraseña
        txtPassword.requestFocus();
    }
}
