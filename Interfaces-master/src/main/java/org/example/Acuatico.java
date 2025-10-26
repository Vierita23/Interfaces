package org.example;


/*
 * Author: Erick Sanguña, Ian Morales, Jesus Viera
 * Fecha: 25/10/2025
 * Clase Acuatico que hereda de Vehiculo e implementa las interfaces Motor y Vela.
 * Representa un vehículo acuático con motor y control mediante vela.
 */
public class Acuatico extends Vehiculo implements Motor, Vela {

    /*
     * Constructor de la clase Acuatico.
     * @param velocidadActual Velocidad actual del vehículo acuático.
     * @param velocidadMaxima Velocidad máxima permitida del vehículo acuático.
     */
    public Acuatico(int velocidadActual, int velocidadMaxima) {
        super(velocidadActual, velocidadMaxima);
    }

    /*
     * Implementación del metodo acelerar heredado de Vehiculo.
     * @param velocidad Valor a incrementar en la velocidad actual.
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
     * Implementación del metodo frenar heredado de Vehiculo.
     * @param velocidad Valor a disminuir en la velocidad actual.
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
     * @param fuerza Parámetro que define la fuerza del motor.
     * @param radio Parámetro que define el radio del motor.
     * @return Revoluciones del motor.
     */
    public int calcularRevolucionMotor(int fuerza, int radio) {
        return (fuerza * radio);
    }

    /*
     * Implementación del metodo recomedarVelocidad heredado de la interfaz Vela.
     * @param velocidadViento Valor de la velocidad del viento.
     */
    public void recomedarVelocidad(int velocidadViento) {
        if (velocidadViento > 80 || velocidadViento < 10) {
            velocidadActual = 0;
        }
    }
}
