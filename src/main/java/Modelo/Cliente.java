/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Cliente extends Usuario { // Herencia aplicada
    private double saldo;

    public Cliente(String cedula, String nombre, String rol, double saldo) {
        super(cedula, nombre, rol); // Llama al constructor del padre
        this.saldo = saldo;
    }
    public double getSaldo() { return saldo; }
}