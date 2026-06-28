/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.calculadora23.model.objeto;

/**
 *
 * @author Sebas
 */
public class Calculadora {
       private double numUno;
    private double numDos;

    public Calculadora() {
    }

    public Calculadora(double numUno, double numDos) {
        this.numUno = numUno;
        this.numDos = numDos;
    }

    public double getNumUno() {
        return numUno;
    }

    public void setNumUno(double numUno) {
        this.numUno = numUno;
    }

    public double getNumDos() {
        return numDos;
    }

    public void setNumDos(double numDos) {
        this.numDos = numDos;

    }

   
}
