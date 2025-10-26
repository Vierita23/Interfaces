package org.example;


/*
 * Author: Erick Sanguña, Ian Morales, Jesus Viera
 * Fecha: 25/10/2025
 * Clase abstracta Vehiculo
 *
 * Una clase abstracta es una clase que no puede ser instanciada directamente,
 * es decir, no se pueden crear objetos a partir de ella.
 * Su principal propósito es servir como modelo o plantilla para que otras clases
 * hereden sus características.
 *
 * Las clases abstractas se utilizan cuando se quiere definir un comportamiento
 * común para un conjunto de clases relacionadas, dejando ciertos detalles
 * sin implementar, para que las subclases los definan según sus propias necesidades.
 */
public abstract class Vehiculo {

    // Atributos de la clase Vehiculo
    int velocidadActual;
    int velocidadMaxima;

    /*
     * Constructor de la clase Vehiculo.
     * @param velocidadActual Parámetro que define la velocidad actual de un vehículo.
     * @param velocidadMaxima Parámetro que define la velocidad máxima permitida para un vehículo.
     */
    public Vehiculo(int velocidadActual, int velocidadMaxima) {
        this.velocidadActual = velocidadActual;
        this.velocidadMaxima = velocidadMaxima;
    }

    /*
     * Metodo que imprime la información del vehículo.
     */
    public void imprimir() {
        System.out.println("Velocidad Actual: " + velocidadActual);
        System.out.println("Velocidad Máxima: " + velocidadMaxima);
    }

    /*
     * Metodo abstracto que permite incrementar la velocidad de un vehículo.
     * @param velocidad Parámetro que define el incremento de la velocidad de un vehículo.
     */
    abstract void acelerar(int velocidad);

    /*
     * Metodo abstracto que permite decrementar la velocidad de un vehículo.
     * @param velocidad Parámetro que define el decremento de la velocidad de un vehículo.
     */
    abstract void frenar(int velocidad);
}
