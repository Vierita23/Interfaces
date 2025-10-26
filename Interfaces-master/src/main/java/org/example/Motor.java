package org.example;


/*
 * Author: Erick Sanguña, Ian Morales, Jesus Viera
 * Fecha: 25/10/2025
 * Esta interfaz denominada Motor modela un motor
 * que será implementado por las clases Terrestre y Acuatico.
 */
public interface Motor {

    /*
     * Mtodo abstracto que permite calcular las revoluciones de un motor
     * a partir de la fuerza y el radio del motor.
     * @param fuerza Parámetro que define la fuerza del motor de un vehículo.
     * @param radio Parámetro que define el radio del motor de un vehículo.
     * @return Número de revoluciones del motor.
     */
    int calcularRevolucionMotor(int fuerza, int radio);
}
