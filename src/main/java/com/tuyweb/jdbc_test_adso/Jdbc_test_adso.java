package com.tuyweb.jdbc_test_adso;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.ResultSet;


public class Jdbc_test_adso {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/test_jdbc";
        String username = "root";
        String password = "";
        
        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            Statement stmt = conn.createStatement();
            
            stmt.execute("""
                         CREATE TABLE IF NOT EXISTS usuarios 
                         (id INT AUTO_INCREMENT PRIMARY KEY, 
                         nombre VARCHAR(50));
                         """);
            
            
            stmt.execute("INSERT INTO usuarios (id, nombre) VALUES (NULL, 'PEDRO');");
            System.out.println("Usuario insertado en la base de datos");
            
            obtenerUsuarios(stmt);
            
            stmt.executeUpdate("UPDATE `usuarios` SET `nombre` = 'JUAN';");
            System.out.println("Usuarios actualizados");
            
            obtenerUsuarios(stmt);
            
            stmt.execute("DELETE FROM usuarios WHERE nombre = 'JUAN';");       
            System.out.println("Usuarios eliminados");
            
            obtenerUsuarios(stmt);            
            
        } catch (SQLException ex) {
            Logger.getLogger(Jdbc_test_adso.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
    }
    
    private static void obtenerUsuarios(Statement stmt) throws SQLException {
        ResultSet rs = stmt.executeQuery("SELECT * FROM usuarios");

        while(rs.next()){
            int id = rs.getInt("id");
            String nombre = rs.getString("nombre");
            System.out.println("Id: " + id + " Nombre: " + nombre);
        }
    }
}
