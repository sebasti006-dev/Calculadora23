module ec.edu.espoch.calculadora23 {

    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.calculadora23 to javafx.fxml;
    opens ec.edu.espoch.calculadora23.controller.interfaces to javafx.fxml;

    exports ec.edu.espoch.calculadora23;
}