/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BDD;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;



/**
 *
 * @author KEVIN
 */
public class CONEXION_BDD {
    
    // 1. AGREGA ESTA LÍNEA AQUÍ (Esta es la "memoria" de tu sesión)
    public static String CUENTA_ACTUAL = "";
  
 public Connection conectar() {
    Connection cn = null;
    try {
        // Asegúrate de que estos datos coincidan con tu configuración de MySQL
        String url = "jdbc:mysql://localhost:3306/transacciones_1?useSSL=false";
        String user = "root";
        String pass = "Weak"; // O "" si usas XAMPP por defecto
        
        Class.forName("com.mysql.cj.jdbc.Driver");
        cn = DriverManager.getConnection(url, user, pass);
        
        // Si llega aquí, la conexión funciona
        System.out.println("CONEXIÓN EXITOSA CON: transacciones_1");
        
    } catch (Exception e) {
        // Si sale este mensaje, NO hay conexión
        System.out.println("ERROR DE CONEXIÓN: " + e.getMessage());
    }
    return cn;

 }
}






