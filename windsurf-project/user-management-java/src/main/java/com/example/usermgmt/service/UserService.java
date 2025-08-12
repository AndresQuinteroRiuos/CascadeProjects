package service;

import com.example.usermgmt.model.Usuario;
import javax.swing.plaf.basic.BasicSliderUI;

public class userService {
    private Usuario[] usuarios=new Usuario[50];
    private int usuarioCount=0;

    public boolean createUser(Usuario actual, Usuario nuevo) {
       if (actual.getRol() != Rol.ADMINISTRADOR) 
            return false;

        if ( BuscarPorUsername(nuevo.getUsername()).isPresent())
            return false;
        
        usuarios[usuarioCount++] = nuevo;
        actual.registrarAccion("Creo el usuario " + nuevo.getUsername());
               
            return true;
        }
            public Optional<Usuario> buscarPorId(String id) {
        for (int i = 0; i < usuarioCount; i++) {
            if (usuarios[i].getId().equals(id))
             return Optional.of(usuarios[i]);
        }
        return Optional.empty()
    }
    Public Optional<Usuario> BuscarPorUsername(String username) {
        for (int i = 0; i < usuarioCount; i++) {
            if (usuarios[i].getUsername().equals(username)) 
                return Optional.of(usuarios[i]);
        }
        return Optional.empty();
    }
     public boolean eliminarUsuario(Usuario actual, String username) {
        if (actual.getRol() != Rol.ADMINISTRADOR) return false;
        for (int i = 0; i < usuarioCount; i++) {
            if (usuarios[i].getUsername().equals(username)) {
                usuarios[i] = usuarios[--usuarioCount];
                actual.registrarAccion("Eliminó usuario: " + username);
                return true;
            }
        }
        return false;
    }

    public Optional<Usuario> iniciarSesion(String username, String contraseña) {
        Optional<Usuario> ou = buscarPorUsername(username);
        if (ou.isEmpty()) return Optional.empty();
        Usuario u = ou.get();
        if (u.verificarContraseña(contraseña)) {
            u.registrarAccion("Inició sesión");
            return Optional.of(u);
        } else {
            u.registrarAccion("Intento fallido de inicio de sesión");
            return Optional.empty();
        }
    }

    public boolean actualizarPerfil(Usuario actual, String nuevoNombre, String actualContraseña, String nuevaContraseña) {
        if (!actual.verificarContraseña(actualContraseña)) return false;
        actual.setNombreCompleto(nuevoNombre);
       actual.actualizarContraseña(actualContraseña, nuevaContraseña);
        actual.registrarAccion("Actualizó su perfil");
        return true;
    }

    public Accion[] verHistorial(Usuario actual) {
        return actual.obtenerHistorial();
    }
}
