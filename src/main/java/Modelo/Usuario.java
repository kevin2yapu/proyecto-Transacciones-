/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Usuario {
    protected String cedula;
    protected String nombre;
    protected String rol;

    // Constructor con parámetros
    public Usuario(String cedula, String nombre, String rol) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.rol = rol;
    }

    // Constructor vacío (LIMPIO - Sin el error)
    public Usuario() {
    }

    // Getters
    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public String getRol() { return rol; }

    // Setters (LIMPIOS - Ahora sí guardan la información)
    public void setRol(String rol) {
        this.rol = rol;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // MÉTODO DE VALIDACIÓN DE CÉDULA ECUATORIANA
    public static boolean validarCedula(String cedula) {
        if (cedula == null || cedula.length() != 10) {
            return false;
        }
        try {
            int provincia = Integer.parseInt(cedula.substring(0, 2));
            if (provincia < 1 || provincia > 24) return false;

            int d10 = Integer.parseInt(cedula.substring(9, 10));
            int suma = 0;
            for (int i = 0; i < 9; i++) {
                int digito = Integer.parseInt(cedula.substring(i, i + 1));
                if (i % 2 == 0) {
                    digito *= 2;
                    if (digito > 9) digito -= 9;
                }
                suma += digito;
            }
            int digitoVerificador = (suma % 10 == 0) ? 0 : 10 - (suma % 10);
            return digitoVerificador == d10;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}