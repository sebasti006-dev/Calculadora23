/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.calculadora23.controller.model;

import ec.edu.espoch.calculadora23.controller.interfaces.CalculadoraFxController;
import ec.edu.espoch.calculadora23.model.acces.InterCalculadora;
import ec.edu.espoch.calculadora23.model.data.Calculadoras;
import ec.edu.espoch.calculadora23.model.objeto.Calculadora;

/**
 *
 * @author Sebas
 */
public class CalculadoraModel {

    public double sumarNumeros(double numeroUno, double numeroDos) {
        return numeroUno + numeroDos;
    }

    public double restarNumeros(double numeroUno, double numeroDos) {
        return numeroUno - numeroDos;
    }

    public double multiplicarNumeros(double numeroUno, double numeroDos) {
        return numeroUno * numeroDos;
    }

    public double dividirNumeros(double numeroUno, double numeroDos) {

        if (numeroDos == 0) {
            throw new ArithmeticException("No se puede dividir para cero");
        }

        return numeroUno / numeroDos;
    }

    public String EnviarNumUno(String numUno) {
        return numUno;
    }

    public void mostrar(double resultado) {
        System.out.println("El resualtado es " + resultado);

    }

    public void mostrarError() {
        System.out.println("Error datos incorrectos");
    }
}
