package org.example;

/*
 * Author: Erick Sanguña, Ian Morales, Jesus Viera
 * Fecha: 25/10/2025
 * Clase Terrestre que hereda de Vehiculo e implementa la interfaz Motor.
 * Simula un vehículo terrestre con sus propios comportamientos.
 */
public class Terrestre extends Vehiculo implements Motor {

    /*
     * Constructor de la clase Terrestre.
     * @param velocidadActual Parámetro que define la velocidad actual del vehículo terrestre.
     * @param velocidadMaxima Parámetro que define la velocidad máxima permitida.
     */
    public Terrestre(int velocidadActual, int velocidadMaxima) {
        // Invoca al constructor de la clase padre
        super(velocidadActual, velocidadMaxima);
    }

    /*
     * Implementación del metodo abstracto acelerar heredado de Vehiculo.
     * Permite incrementar la velocidad del vehículo terrestre.
     * @param velocidad Parámetro que define el incremento de la velocidad.
     */
    public void acelerar(int velocidad) {
        int vel = velocidadActual + velocidad;
        if (vel > velocidadMaxima) {
            System.out.println("Supera la velocidad máxima permitida");
        } else {
            velocidadActual = vel;
        }
    }

    /*
     * Implementación del metodo abstracto frenar heredado de Vehiculo.
     * Permite decrementar la velocidad del vehículo terrestre.
     * @param velocidad Parámetro que define el decremento de la velocidad.
     */
    public void frenar(int velocidad) {
        int vel = velocidadActual - velocidad;
        if (vel < 0) {
            System.out.println("La velocidad no puede ser negativa");
        } else {
            velocidadActual = vel;
        }
    }

    /*
     * Implementación del metodo calcularRevolucionMotor heredado de la interfaz Motor.
     * Calcula las revoluciones del motor como la multiplicación de la fuerza por el radio.
     * @param fuerza Parámetro que define la fuerza del motor.
     * @param radio Parámetro que define el radio del motor.
     * @return Revoluciones del motor.
     */
    public int calcularRevolucionMotor(int fuerza, int radio) {
        return (fuerza * radio);
    }
}
