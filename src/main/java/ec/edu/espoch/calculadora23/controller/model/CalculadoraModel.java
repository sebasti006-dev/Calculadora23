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
    private Calculadora calculadora;
    private CalculadoraFxController controllerInterface;
    private InterCalculadora metodosCalcu = new Calculadoras();

  public CalculadoraModel(CalculadoraFxController controllerInterface) {

        this.controllerInterface = controllerInterface;
        this.calculadora = new Calculadora();
        this.metodosCalcu = new Calculadoras();
  }
   InterCalculadora metodoCalculo= new Calculadoras();
public void controlador() {
   double numUno= Double.parseDouble(controllerInterface.getNumero1() );
   double numDos= Double.parseDouble(controllerInterface.getNumero2() );
    
    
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
