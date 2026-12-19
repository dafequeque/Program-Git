/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemaclientes.dao;

import com.sistemaclientes.conexion.ConexionBD;
import com.sistemaclientes.modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Clase DAO para gestionar los usuarios.
 */
public class UsuarioDAO {

    // Método para registrar un usuario
    public boolean registrar(Usuario usuario) {

        String sql = "INSERT INTO usuarios(usuario, password) VALUES (?, ?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getUsuario());
            ps.setString(2, usuario.getPassword());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al registrar usuario: " + e.getMessage());
            return false;
        }
    }

    // Método para validar el inicio de sesión
    public boolean login(Usuario usuario) {

        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND password = ?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getUsuario());
            ps.setString(2, usuario.getPassword());

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            System.out.println("Error en el login: " + e.getMessage());
            return false;
        }
    }
}
