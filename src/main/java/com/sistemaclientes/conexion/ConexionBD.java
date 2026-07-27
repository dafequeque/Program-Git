/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemaclientes.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de establecer la conexión con la base de datos MySQL.
 * 
 */
public class ConexionBD {

    // URL de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/sistemaclientes";

    // Usuario de MySQL
    private static final String USUARIO = "root";

    // Contraseña de MySQL
    private static final String PASSWORD = "Programacion.david13";

    /**
     * Método que devuelve una conexión con la base de datos.
     * @return Connection
     */
    public static Connection getConexion() {

        Connection conexion = null;

        try {

            // Cargar el driver JDBC
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Crear la conexión
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);

            System.out.println("Conexión realizada correctamente.");

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        
        }

    

        return conexion;
    }
}