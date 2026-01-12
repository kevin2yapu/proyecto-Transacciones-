/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BDD;

/**
 *
 * @author KEVIN
 */
public class main {
    public static void main(String[] args) {
    BDD.CONEXION_BDD test = new BDD.CONEXION_BDD();
    if (test.conectar() != null) {
        javax.swing.JOptionPane.showMessageDialog(null, "¡Conexión Establecida con Éxito!");
    } else {
        javax.swing.JOptionPane.showMessageDialog(null, "Fallo al conectar a la base de datos.");
    }
}
}
