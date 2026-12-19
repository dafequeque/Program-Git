/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaclientesweb.resources;

import com.sistemaclientes.dao.ClienteDAO;
import com.sistemaclientes.modelo.Cliente;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("clientes")
public class ClienteResource {

    private ClienteDAO dao = new ClienteDAO();

    // Listar todos los clientes
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Cliente> listarClientes() {
        return dao.listarClientes();
    }

    // Buscar cliente por ID
    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Cliente buscarCliente(@PathParam("id") int id) {
        return dao.buscarCliente(id);
    }

    // Registrar cliente
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String guardarCliente(Cliente cliente) {

        if (dao.guardarCliente(cliente)) {
            return "{\"mensaje\":\"Cliente registrado correctamente\"}";
        } else {
            return "{\"mensaje\":\"Error al registrar cliente\"}";
        }

    }

    // Actualizar cliente
    @PUT
    @Path("{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String actualizarCliente(@PathParam("id") int id, Cliente cliente) {

        cliente.setId(id);

        if (dao.actualizarCliente(cliente)) {
            return "{\"mensaje\":\"Cliente actualizado correctamente\"}";
        } else {
            return "{\"mensaje\":\"Error al actualizar cliente\"}";
        }

    }

    // Eliminar cliente
    @DELETE
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public String eliminarCliente(@PathParam("id") int id) {

        if (dao.eliminarCliente(id)) {
            return "{\"mensaje\":\"Cliente eliminado correctamente\"}";
        } else {
            return "{\"mensaje\":\"Error al eliminar cliente\"}";
        }

    }

}
