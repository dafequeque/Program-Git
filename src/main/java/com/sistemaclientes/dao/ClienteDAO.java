/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemaclientes.dao;

import com.sistemaclientes.conexion.ConexionBD;
import com.sistemaclientes.modelo.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de realizar las operaciones CRUD de la tabla clientes.
 *
 */
public class ClienteDAO {

    // Registrar cliente
    public boolean guardarCliente(Cliente cliente) {

        String sql = "INSERT INTO clientes(nombre,apellido,correo,telefono) VALUES(?,?,?,?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setString(3, cliente.getCorreo());
            ps.setString(4, cliente.getTelefono());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println("Error al guardar: " + e.getMessage());

            return false;
        }

    }

    // Mostrar todos los clientes
    public List<Cliente> listarClientes() {

        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT * FROM clientes";

        try (Connection con = ConexionBD.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Cliente cliente = new Cliente();

                cliente.setId(rs.getInt("id"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setCorreo(rs.getString("correo"));
                cliente.setTelefono(rs.getString("telefono"));

                lista.add(cliente);

            }

        } catch (SQLException e) {

            System.out.println("Error al listar: " + e.getMessage());

        }

        return lista;

    }

    // Buscar cliente por ID
    public Cliente buscarCliente(int id) {

        Cliente cliente = null;

        String sql = "SELECT * FROM clientes WHERE id=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                cliente = new Cliente();

                cliente.setId(rs.getInt("id"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setCorreo(rs.getString("correo"));
                cliente.setTelefono(rs.getString("telefono"));

            }

        } catch (SQLException e) {

            System.out.println("Error al buscar: " + e.getMessage());

        }

        return cliente;

    }

    // Actualizar cliente
    public boolean actualizarCliente(Cliente cliente) {

        String sql = "UPDATE clientes SET nombre=?, apellido=?, correo=?, telefono=? WHERE id=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setString(3, cliente.getCorreo());
            ps.setString(4, cliente.getTelefono());
            ps.setInt(5, cliente.getId());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println("Error al actualizar: " + e.getMessage());

            return false;

        }

    }

    // Eliminar cliente
    public boolean eliminarCliente(int id) {

        String sql = "DELETE FROM clientes WHERE id=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println("Error al eliminar: " + e.getMessage());

            return false;

        }

    }

}
