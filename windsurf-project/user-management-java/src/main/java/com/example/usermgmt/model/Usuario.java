/**
 * User entity with encapsulated password and per-user action history (fixed-size array).
 */
package com.example.usermgmt.model;

import java.util.Arrays;

public class Usuario  {
    private String id;
    private String nombreCompleto;
    private String username;
    private String contraseña;
    private Rol rol;
    private Accion[] historial;
    private int accionCount;

    private int intentosFallidos;
    private boolean bloqueadoPermanentemente;

    public Usuario(String id, String nombreCompleto, String username, String contraseña, Rol rol) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.username = username;
        this.contraseña = contraseña;
        this.rol = rol;
        this.historial = new Accion[100];
        this.accionCount = 0;
    }

    public boolean verificarContraseña(String input) {
        return this.contraseña.equals(input);
    }

    public void actualizarContraseña(String actual, String nueva) {
        if (verificarContraseña(actual)) {
            this.contraseña = nueva;
            registrarAccion("Actualizó su contraseña");
        }
    }

    public void registrarAccion(String descripcion) {
        if (accionCount < historial.length) {
            historial[accionCount++] = new Accion(descripcion, System.currentTimeMillis());
        }
    }

    public Accion[] obtenerHistorial() {
        return Arrays.copyOf(historial, accionCount);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public Accion[] getHistorial() {
        return historial;
    }

    public void setHistorial(Accion[] historial) {
        this.historial = historial;
    }

    public int getAccionCount() {
        return accionCount;
    }

    public void setAccionCount(int accionCount) {
        this.accionCount = accionCount;
    }

    public int getIntentosFallidos() {
        return intentosFallidos;
    }

    public void setIntentosFallidos(int intentosFallidos) {
        this.intentosFallidos = intentosFallidos;
    }

    public boolean isBloqueadoPermanentemente() {
        return bloqueadoPermanentemente;
    }

    public void setBloqueadoPermanentemente(boolean bloqueadoPermanentemente) {
        this.bloqueadoPermanentemente = bloqueadoPermanentemente;
    }

   
}
