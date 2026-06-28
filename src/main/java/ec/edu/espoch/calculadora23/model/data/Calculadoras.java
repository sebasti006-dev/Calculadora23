/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.calculadora23.model.data;

import ec.edu.espoch.calculadora23.model.acces.InterCalculadora;
import ec.edu.espoch.calculadora23.model.objeto.Calculadora;

/**
 *
 * @author Sebas
 */
public class Calculadoras implements InterCalculadora {

    @Override
    public double sumar(Calculadora calculadora) {

        return calculadora.getNumUno() + calculadora.getNumDos();

    }

    @Override

    public double restar(Calculadora calculadora) {
        return calculadora.getNumUno() - calculadora.getNumDos();
    }

    @Override
    public double multiplicar(Calculadora calculadora) {
        return calculadora.getNumUno() * calculadora.getNumDos();
    }

    @Override
    public double dividir(Calculadora calculadora) {
        return calculadora.getNumUno() / calculadora.getNumDos();
    }

}
