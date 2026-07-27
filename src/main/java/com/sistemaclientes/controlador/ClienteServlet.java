/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemaclientes.controlador;

import com.sistemaclientes.dao.ClienteDAO;
import com.sistemaclientes.modelo.Cliente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * Servlet encargado de administrar las operaciones del módulo de clientes.
 * 
 */
@WebServlet("/ClienteServlet")
public class ClienteServlet extends HttpServlet {

    ClienteDAO dao = new ClienteDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {

            case "listar":

                List<Cliente> lista = dao.listarClientes();

                request.setAttribute("clientes", lista);

                request.getRequestDispatcher("clientes.jsp").forward(request, response);

                break;

            case "eliminar":

                int idEliminar = Integer.parseInt(request.getParameter("id"));

                dao.eliminarCliente(idEliminar);

                response.sendRedirect("ClienteServlet?accion=listar");

                break;

            case "editar":

                int idEditar = Integer.parseInt(request.getParameter("id"));

                Cliente cliente = dao.buscarCliente(idEditar);

                request.setAttribute("cliente", cliente);

                request.getRequestDispatcher("editarCliente.jsp").forward(request, response);

                break;

            default:

                response.sendRedirect("ClienteServlet?accion=listar");

                break;
        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion.equals("guardar")) {

            Cliente cliente = new Cliente();

            cliente.setNombre(request.getParameter("nombre"));
            cliente.setApellido(request.getParameter("apellido"));
            cliente.setCorreo(request.getParameter("correo"));
            cliente.setTelefono(request.getParameter("telefono"));

            dao.guardarCliente(cliente);

            response.sendRedirect("ClienteServlet?accion=listar");

        } else if (accion.equals("actualizar")) {

            Cliente cliente = new Cliente();

            cliente.setId(Integer.parseInt(request.getParameter("id")));
            cliente.setNombre(request.getParameter("nombre"));
            cliente.setApellido(request.getParameter("apellido"));
            cliente.setCorreo(request.getParameter("correo"));
            cliente.setTelefono(request.getParameter("telefono"));

            dao.actualizarCliente(cliente);

            response.sendRedirect("ClienteServlet?accion=listar");

        }

    }

}
