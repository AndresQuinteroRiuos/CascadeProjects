package view;


import java.util.Optional;
import java.util.Scanner;

public class consolaApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final UserService servicio = new UserService();
    private static Usuario usuarioActual = null;

    public static void main(String[] args) {
        inicializarAdmin();
        while (true) {
            if (usuarioActual == null) {
                mostrarMenuLogin();
            } else {
                mostrarMenuPrincipal();
            }
        }
    }

    private static void inicializarAdmin() {
        Usuario admin = new Usuario("1", "Admin Principal", "admin", "admin123", Rol.ADMINISTRADOR);
        servicio.crearUsuario(admin, admin); // Se auto-crea para pruebas
    }

    private static void mostrarMenuLogin() {
        System.out.println("\n--- INICIO DE SESIÓN ---");
        System.out.print("Usuario: ");
        String username = scanner.nextLine();
        System.out.print("Contraseña: ");
        String password = scanner.nextLine();

        Optional<Usuario> login = servicio.iniciarSesion(username, password);
        if (login.isPresent()) {
            usuarioActual = login.get();
            System.out.println(" Inicio de sesión exitoso.");
        } else {
            System.out.println(" Credenciales incorrectas.");
        }
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Ver perfil");
        System.out.println("2. Actualizar perfil");
        System.out.println("3. Ver historial");
        if (usuarioActual.getRol() == Rol.ADMINISTRADOR) {
            System.out.println("4. Crear usuario");
            System.out.println("5. Eliminar usuario");
        }
        System.out.println("0. Cerrar sesión");

        System.out.print("Opción: ");
        int opcion = Integer.parseInt(scanner.nextLine());

        switch (opcion) {
            case 1 -> mostrarPerfil();
            case 2 -> actualizarPerfil();
            case 3 -> verHistorial();
            case 4 -> {
                if (usuarioActual.getRol() == Rol.ADMINISTRADOR) crearUsuario();
            }
            case 5 -> {
                if (usuarioActual.getRol() == Rol.ADMINISTRADOR) eliminarUsuario();
            }
            case 0 -> usuarioActual = null;
            default -> System.out.println("Opción inválida.");
        }
    }

    private static void mostrarPerfil() {
        System.out.println("\n Perfil:");
        System.out.println("Nombre: " + usuarioActual.getNombreCompleto());
        System.out.println("Usuario: " + usuarioActual.getUsername());
        System.out.println("Rol: " + usuarioActual.getRol());
    }

    private static void actualizarPerfil() {
        System.out.print("Nuevo nombre completo: ");
        String nuevoNombre = scanner.nextLine();
        System.out.print("Contraseña actual: ");
        String actual = scanner.nextLine();
        System.out.print("Nueva contraseña: ");
        String nueva = scanner.nextLine();

        boolean actualizado = servicio.actualizarPerfil(usuarioActual, nuevoNombre, actual, nueva);
        System.out.println(actualizado ? " Perfil actualizado." : " Falló la actualización.");
    }

    private static void verHistorial() {
        System.out.println("\n Historial de acciones:");
        for (Accion a : servicio.verHistorial(usuarioActual)) {
            System.out.println(a);
        }
    }

    private static void crearUsuario() {
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Contraseña: ");
        String password = scanner.nextLine();
        System.out.print("Rol (ADMINISTRADOR/ESTANDAR): ");
        Rol rol = Rol.valueOf(scanner.nextLine().toUpperCase());

        Usuario nuevo = new Usuario(id, nombre, username, password, rol);
        boolean creado = servicio.crearUsuario(usuarioActual, nuevo);
        System.out.println(creado ? " Usuario creado." : " No se pudo crear.");
    }

    private static void eliminarUsuario() {
        System.out.print("Username a eliminar: ");
        String username = scanner.nextLine();
        boolean eliminado = servicio.eliminarUsuario(usuarioActual, username);
        System.out.println(eliminado ? " Usuario eliminado." : " No se pudo eliminar.");
    }
}
