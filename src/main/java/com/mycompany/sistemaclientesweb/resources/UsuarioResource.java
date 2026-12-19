/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaclientesweb.resources;

import com.sistemaclientes.dao.UsuarioDAO;
import com.sistemaclientes.modelo.Usuario;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

/**
 * Servicio web para registro e inicio de sesión.
 */
@Path("usuario")
public class UsuarioResource {

    private UsuarioDAO dao = new UsuarioDAO();

    /**
     * Servicio para registrar un usuario.
     */
    @POST
    @Path("registro")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String registrar(Usuario usuario) {

        if (dao.registrar(usuario)) {
            return "{\"mensaje\":\"Usuario registrado correctamente\"}";
        } else {
            return "{\"mensaje\":\"Error al registrar el usuario\"}";
        }

    }

    /**
     * Servicio para iniciar sesión.
     */
    @POST
    @Path("login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String login(Usuario usuario) {

        if (dao.login(usuario)) {
            return "{\"mensaje\":\"Autenticación satisfactoria\"}";
        } else {
            return "{\"mensaje\":\"Error en la autenticación\"}";
        }

    }

}
