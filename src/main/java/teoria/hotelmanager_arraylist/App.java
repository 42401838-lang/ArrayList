package teoria.hotelmanager_arraylist;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * Clase principal de la aplicación Hotel Manager. Se encarga de iniciar JavaFX
 * y cargar las vistas.
 */
public class App extends Application {

    // Escena principal de la aplicación
    private static Scene scene;

    // Ventana principal
    private static Stage stage;

    /**
     * Método que inicia la aplicación.
     */
    @Override
    public void start(Stage stage) throws IOException {

        // Guarda la ventana principal
        App.stage = stage;

        // Carga la vista del login
        scene = new Scene(loadFXML("login-view"), 380, 400);

        // Configuración de la ventana
        stage.setScene(scene);
        stage.setTitle("Hotel Manager");
        stage.setResizable(false);

        // Muestra la ventana
        stage.show();
    }

    /**
     * Cambia la vista actual.
     */
    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * Carga un archivo FXML.
     */
    private static Parent loadFXML(String fxml) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                App.class.getResource("/teoria/hotelmanager_arraylist/" + fxml + ".fxml"));

        return fxmlLoader.load();
    }

    /**
     * Obtiene la escena principal.
     */
    public static Scene getScene() {
        return scene;
    }

    /**
     * Obtiene la ventana principal.
     */
    public static Stage getStage() {
        return stage;
    }

    /**
     * Método principal que ejecuta la aplicación.
     */
    public static void main(String[] args) {
        launch();
    }
}
