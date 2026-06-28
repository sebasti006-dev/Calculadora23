/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package ec.edu.espoch.calculadora23.controller.interfaces;

import ec.edu.espoch.calculadora23.model.objeto.Calculadora;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Sebas
 */
public class CalculadoraFxController {

    @FXML
    private TextField txtNumero1;

    @FXML
    private TextField txtNumero2;

    @FXML
    private Label lblResultado;

    private Calculadora calculadora;

    @FXML
    private void sumarNumeros() {

        double numeroUno = Double.parseDouble(txtNumero1.getText());
        double numeroDos = Double.parseDouble(txtNumero2.getText());

        double resultado = numeroUno + numeroDos;
        this.lblResultado.setText("Resultado: " + resultado);

    }

    @FXML
    private void restarNumeros() {

        double numeroUno = Double.parseDouble(txtNumero1.getText());
        double numeroDos = Double.parseDouble(txtNumero2.getText());

        double resultado = numeroUno - numeroDos;
        this.lblResultado.setText("Resultado: " + resultado);

    }

    @FXML
    private void multiplicarNumeros() {

        double numeroUno = Double.parseDouble(txtNumero1.getText());
        double numeroDos = Double.parseDouble(txtNumero2.getText());

        double resultado = numeroUno * numeroDos;
        this.lblResultado.setText("Resultado: " + resultado);

    }

    @FXML
    private void dividirNumeros() {

        double numeroUno = Double.parseDouble(txtNumero1.getText());
        double numeroDos = Double.parseDouble(txtNumero2.getText());
        if (numeroDos == 0) {
            lblResultado.setText("Error: No se puede dividir para cero.");
            return;
        }

        double resultado = numeroUno / numeroDos;
        this.lblResultado.setText("Resultado: " + resultado);
    }

    public String getNumero1() {
        return txtNumero1.getText();
    }

    public String getNumero2() {
        return txtNumero2.getText();
    }

    public void mostrar(double resultado) {
        lblResultado.setText("Resultado: " + resultado);
    }

    public void mostrarError() {
        lblResultado.setText("Error de datos");

    }

}
