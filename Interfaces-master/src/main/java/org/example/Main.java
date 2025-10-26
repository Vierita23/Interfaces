package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*
 * Clase principal del programa.
 * Crea objetos de tipo Terrestre y Acuatico e invoca sus métodos.
 */
public class Main {
    public static void main(String[] args) {

        // Creación de un vehículo terrestre
        Terrestre camioneta = new Terrestre(100, 250);
        System.out.println("Camioneta:");
        camioneta.imprimir();
        camioneta.acelerar(50);
        System.out.println("Nueva Velocidad actual = " + camioneta.velocidadActual);

        // Creación de un vehículo acuático
        Acuatico motoAcuatica = new Acuatico(50, 110);
        System.out.println("\nMoto acuática:");
        motoAcuatica.imprimir();
        System.out.println("Revoluciones del motor = " + motoAcuatica.calcularRevolucionMotor(80, 30));
        motoAcuatica.recomedarVelocidad(20);
    }
}