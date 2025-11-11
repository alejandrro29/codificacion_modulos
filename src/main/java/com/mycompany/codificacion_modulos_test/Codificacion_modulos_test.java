package com.mycompany.codificacion_modulos_test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Codificacion_modulos_test {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/codificacion_modulos";
        String username = "root";
        String password = "";
        
        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            Statement stmt = conn.createStatement();
            
            stmt.execute("""
                         CREATE TABLE IF NOT EXISTS usuarios
                         (id INT AUTO_INCREMENT PRIMARY KEY,
                         nombre VARCHAR (50));
                         """);
            
            stmt.execute("INSERT INTO `usuarios` (`id`, `nombre`) VALUES (NULL, 'Pedro');");
            System.out.println("usuario insertado en la base de datos");
            
            obtenerUsuario(stmt);
                  
            stmt.executeUpdate("UPDATE `usuarios` SET `nombre` = 'Juan';");
            System.out.println("Usuarios actualizados");
            
            obtenerUsuario(stmt);
            
            stmt.execute("DELETE FROM usuarios WHERE nombre = 'Juan';");
            System.out.println("Usuarios eliminados");
            
            obtenerUsuario(stmt);

        } catch (SQLException ex) {
            Logger.getLogger(Codificacion_modulos_test.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    private static void obtenerUsuario(Statement stmt) throws SQLException{
        ResultSet rs = stmt.executeQuery("SELECT * FROM usuarios");
        
            while (rs.next()){
                int id = rs.getInt("Id");
                String nombre = rs.getString("nombre");
                System.out.println("Id: " + id + " Nombre: " + nombre);
            }
    }
}
