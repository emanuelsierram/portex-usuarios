package com.portex.usuarios.dominio.servicio;

import com.portex.usuarios.dominio.modelo.dto.DtoUsuario;
import com.portex.usuarios.dominio.puerto.repositorio.RepositorioUsuario;

public class ServicioGestionarUsuario {

    private final RepositorioUsuario repositorioUsuario;

    public ServicioGestionarUsuario(RepositorioUsuario repositorioUsuario) {
        this.repositorioUsuario = repositorioUsuario;
    }

    public void crear(DtoUsuario usuario) {
        repositorioUsuario.crear(usuario);
    }

    public void asignarRol(String usuario, String rol) {
        repositorioUsuario.asignarRol(usuario, rol);
    }

    public void eliminarRol(String usuario, String rol) {
        repositorioUsuario.eliminarRol(usuario, rol);
    }

    public void eliminar(String usuario) {
        repositorioUsuario.eliminar(usuario);
    }

    public void desactivar(String usuario) {
        repositorioUsuario.desactivar(usuario);
    }
}
