/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.transaccionesproyecto;

import vistas.InicioSesion;

/**
 *
 * @author KEVIN
 */
public class TransaccionesProyecto {

    public static void main(String[] args) {
     




  
        // Establecemos el orden: Primero el Login
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // Instanciamos y mostramos la primera ventana
                InicioSesion login = new InicioSesion();
                login.setVisible(true);
                login.setLocationRelativeTo(null); // Centra la ventana en la pantalla
            }
        });
    }
}
    

