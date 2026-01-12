package BDD;

import Modelo.Usuario;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class usuario_bdd {

    // Método de conexión unificado para evitar errores de "symbol"
    private Connection conectar() {
        return new BDD.CONEXION_BDD().conectar();
    }
    
   public String[] validarAcceso(String cedula, String pass) {
    String[] info = new String[3]; // [Nombre, Rol, Estado]
    // Unimos la tabla Usuario con Cuenta para verificar el estado
    String sql = "SELECT u.nombres, u.rol, c.estado_cuenta " +
                 "FROM usuario u " +
                 "JOIN Cuenta c ON u.cedula_u = c.fk_cedula_u " +
                 "WHERE u.cedula_u = ? AND u.contraseña = ?";

    try (Connection cn = conectar();
         PreparedStatement pst = cn.prepareStatement(sql)) {
        
        pst.setString(1, cedula);
        pst.setString(2, pass);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            info[0] = rs.getString("nombres");
            info[1] = rs.getString("rol");
            info[2] = rs.getString("estado_cuenta"); // Guardamos el estado
        }
    } catch (SQLException e) {
        System.out.println("Error en login: " + e.getMessage());
    }
    return info;
}

    public boolean ejecutarTransferenciaConDesc(String origen, String destino, double monto, String desc) {
        String sql = "{call sp_transferir_dinero_completo(?, ?, ?, ?)}";
        try (Connection cn = conectar();
             CallableStatement cs = cn.prepareCall(sql)) {
            
            cs.setString(1, origen);
            cs.setString(2, destino);
            cs.setDouble(3, monto);
            cs.setString(4, desc);
            
            cs.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("ERROR DE BASE DE DATOS: " + e.getMessage());
            return false;
        }
    }

    public boolean ejecutarRetiroSP(String cuenta, double monto, String clave) {
        String sql = "{call sp_realizar_retiro(?, ?, ?)}";
        try (Connection cn = conectar();
             CallableStatement cs = cn.prepareCall(sql)) {
            
            cs.setString(1, cuenta);
            cs.setDouble(2, monto);
            cs.setString(3, clave);
            
            cs.execute();
            return true;
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Error en Retiro: " + e.getMessage());
            return false;
        }
    }

    public String consultarSaldoVista(String numCuenta) {
        String info = "";
        String sql = "SELECT * FROM vista_consulta_saldo WHERE numero_cuenta = ?";
        
        try (Connection cn = conectar();
             PreparedStatement pst = cn.prepareStatement(sql)) {
            
            pst.setString(1, numCuenta);
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                info = "Cliente: " + rs.getString("nombres") + " " + rs.getString("apellidos") + "\n" +
                       "Cuenta: " + rs.getString("numero_cuenta") + " (" + rs.getString("tipo_cuenta") + ")\n" +
                       "Saldo Disponible: $" + rs.getDouble("saldo_cuenta");
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar saldo: " + e.getMessage());
        }
        return info;
    }

public DefaultTableModel obtenerReporte(String numCuenta) {
    DefaultTableModel modelo = new DefaultTableModel();
    modelo.addColumn("Fecha");
    modelo.addColumn("Operación");
    modelo.addColumn("Monto");
    modelo.addColumn("Detalle");

    // USAMOS 'cuenta_destino' PORQUE ES LA COLUMNA QUE SÍ EXISTE EN TU BASE DE DATOS
    String sql = "SELECT fecha, tipo_transaccion, monto, descripcion FROM Transacciones " +
                 "WHERE cuenta_destino = ? ORDER BY fecha DESC";
    
    try (Connection cn = conectar();
         PreparedStatement pst = cn.prepareStatement(sql)) {
        
        pst.setString(1, numCuenta);
        ResultSet rs = pst.executeQuery();
        
        while (rs.next()) {
            Object[] fila = new Object[4];
            fila[0] = rs.getTimestamp("fecha");
            fila[1] = rs.getString("tipo_transaccion");
            fila[2] = rs.getDouble("monto");
            fila[3] = rs.getString("descripcion");
            modelo.addRow(fila);
        }
    } catch (SQLException e) {
        // Esto es lo que imprime el error en tu consola
        System.out.println("Error en Reporte: " + e.getMessage());
    }
    return modelo;
}

    public String obtenerNumeroCuenta(String cedula) {
    String cuenta = "";
    // El nombre correcto según tu imagen es 'fk_cedula_u'
    String sql = "SELECT numero_cuenta FROM Cuenta WHERE fk_cedula_u = ?"; 
    
    try (Connection cn = conectar(); 
         PreparedStatement pst = cn.prepareStatement(sql)) {
        pst.setString(1, cedula);
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            cuenta = rs.getString("numero_cuenta");
        }
    } catch (SQLException e) {
        System.out.println("Error al obtener cuenta: " + e.getMessage());
    }
    return cuenta;
}
    
    public boolean sp_deposito(String cuenta, double monto) {
    // Usamos CallableStatement porque es un procedimiento almacenado de MySQL
    String sql = "{CALL sp_deposito(?, ?)}"; 
    try (Connection cn = conectar();
         CallableStatement cst = cn.prepareCall(sql)) {
        
        cst.setString(1, cuenta);
        cst.setDouble(2, monto);
        
        // Ejecutamos el procedimiento en la base de datos
        cst.execute(); 
        return true;
    } catch (SQLException e) {
        System.out.println("Error al ejecutar depósito: " + e.getMessage());
        return false;
    }
}
    
    public boolean cambiarContrasena(String cedula, String nuevaPass) {
    // Usamos el nombre exacto que me indicaste
    String sql = "{CALL sp_cambiar_contrasena(?, ?)}"; 
    try (Connection cn = conectar();
         CallableStatement cst = cn.prepareCall(sql)) {
        
        cst.setString(1, cedula);
        cst.setString(2, nuevaPass);
        
        cst.execute();
        return true;
    } catch (SQLException e) {
        System.out.println("Error al ejecutar SP cambiar contraseña: " + e.getMessage());
        return false;
    }
}
    
    public boolean cambiarEstadoCuenta(String cuenta, String estado) {
    String sql = "{CALL sp_cambiar_estado_cuenta(?, ?)}"; 
    try (Connection cn = conectar();
         CallableStatement cst = cn.prepareCall(sql)) {
        
        cst.setString(1, cuenta);
        cst.setString(2, estado);
        cst.execute();
        return true; // Aquí sí es válido el return
    } catch (SQLException e) {
        System.out.println("Error al cambiar estado: " + e.getMessage());
        return false;
    }
}
}
