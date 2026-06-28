package ec.edu.espoch.calculadora23;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/ec/edu/espoch/calculadora23/CalculadoraFx.fxml")
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Calculadora JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
    

