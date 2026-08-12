package com.gestordetareas;

import com.gestordetareas.service.GestorTareas;
import com.gestordetareas.model.*;

import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Clase principal del Gestor de Tareas.
 * 
 * Proporciona un menú interactivo por consola para gestionar usuarios y tareas.
 * Utiliza Scanner para la entrada y System.out para la salida.
 * 
 * Requisitos: 10.1, 10.4, 10.6, 10.7, 13.6
 */
public class Main {
    
    private static GestorTareas gestor;
    private static Scanner scanner;
    
    /**
     * Punto de entrada del programa.
     * 
     * Inicializa el gestor y el scanner, luego entra en el bucle principal
     * que muestra el menú y procesa las opciones hasta que el usuario decide salir.
     */
    public static void main(String[] args) {
        gestor = new GestorTareas();
        scanner = new Scanner(System.in);
        
        try {
            boolean continuar = true;
            
            while (continuar) {
                mostrarMenu();
                
                try {
                    int opcion = scanner.nextInt();
                    scanner.nextLine(); // Consumir el salto de línea
                    
                    if (opcion == 11) {
                        System.out.println("\n¡Gracias por usar el Gestor de Tareas!");
                        continuar = false;
                    } else {
                        ejecutarOpcion(opcion);
                    }
                } catch (InputMismatchException e) {
                    System.out.println("\nError: Ingrese un número válido");
                    scanner.nextLine(); // Limpiar el buffer
                }
            }
        } catch (Exception e) {
            System.out.println("\nError inesperado: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
    
    /**
     * Muestra el menú principal con todas las opciones disponibles.
     * 
     * Requisitos: 10.1, 10.5
     */
    private static void mostrarMenu() {
        System.out.println("\n========================================");
        System.out.println("        GESTOR DE TAREAS");
        System.out.println("========================================");
        System.out.println("1. Registrar usuario");
        System.out.println("2. Crear tarea");
        System.out.println("3. Asignar tarea a usuario");
        System.out.println("4. Cambiar estado de tarea");
        System.out.println("5. Consultar tareas por usuario");
        System.out.println("6. Filtrar tareas por prioridad");
        System.out.println("7. Filtrar tareas por estado");
        System.out.println("8. Mostrar todas las tareas");
        System.out.println("9. Buscar tarea por ID");
        System.out.println("10. Mostrar todos los usuarios");
        System.out.println("11. Salir");
        System.out.println("========================================");
        System.out.print("Seleccione una opción: ");
    }
    
    /**
     * Ejecuta la opción seleccionada por el usuario.
     * 
     * Requisitos: 10.2, 10.3
     */
    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                registrarUsuario();
                break;
            case 2:
                crearTarea();
                break;
            case 3:
                asignarTarea();
                break;
            case 4:
                cambiarEstado();
                break;
            case 5:
                consultarTareasPorUsuario();
                break;
            case 6:
                filtrarPorPrioridad();
                break;
            case 7:
                filtrarPorEstado();
                break;
            case 8:
                mostrarTodasLasTareas();
                break;
            case 9:
                mostrarTareaPorId();
                break;
            case 10:
                mostrarUsuarios();
                break;
            default:
                System.out.println("\nOpción inválida. Por favor seleccione una opción del 1 al 11.");
        }
    }
    
    /**
     * Registra un nuevo usuario en el sistema.
     * 
     * Requisitos: 1.1, 1.4, 1.7, 11.1, 11.5
     */
    private static void registrarUsuario() {
        System.out.println("\n--- Registrar Usuario ---");
        
        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Ingrese correo electrónico: ");
        String correo = scanner.nextLine();
        
        if (nombre.trim().isEmpty()) {
            System.out.println("Error: El nombre no puede estar vacío");
            return;
        }
        
        try {
            Usuario usuario = gestor.registrarUsuario(nombre, correo);
            if (usuario != null) {
                System.out.println("Usuario registrado exitosamente con ID: " + usuario.getId());
            } else {
                System.out.println("Error: No se pudo registrar el usuario");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Crea una nueva tarea en el sistema.
     * 
     * Requisitos: 2.1, 2.2, 2.5, 4.1, 4.3, 5.1, 5.5, 11.4, 11.5, 11.6
     */
    private static void crearTarea() {
        System.out.println("\n--- Crear Tarea ---");
        
        System.out.print("Ingrese título: ");
        String titulo = scanner.nextLine();
        
        System.out.print("Ingrese descripción: ");
        String descripcion = scanner.nextLine();
        
        System.out.println("\nPrioridades disponibles: BAJA, MODERADA, ALTA");
        System.out.print("Ingrese prioridad: ");
        String prioridadStr = scanner.nextLine();
        
        Prioridad prioridad;
        try {
            prioridad = Prioridad.fromString(prioridadStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
        
        if (titulo.trim().isEmpty()) {
            System.out.println("Error: El título no puede estar vacío");
            return;
        }
        
        Tarea tarea = gestor.crearTarea(titulo, descripcion, prioridad);
        if (tarea != null) {
            System.out.println("Tarea creada exitosamente con ID: " + tarea.getId()
                    + " y estado POR_REALIZAR");
        } else {
            System.out.println("Error: No se pudo crear la tarea");
        }
    }
    
    /**
     * Asigna una tarea a un usuario.
     * 
     * Requisitos: 3.1, 3.2, 3.3, 11.5
     */
    private static void asignarTarea() {
        System.out.println("\n--- Asignar Tarea a Usuario ---");
        
        try {
            System.out.print("Ingrese ID de la tarea: ");
            int idTarea = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Ingrese ID del usuario: ");
            int idUsuario = scanner.nextInt();
            scanner.nextLine();
            
            Tarea tarea = gestor.obtenerTareaPorId(idTarea);
            if (tarea == null) {
                System.out.println("Error: No existe una tarea con ese ID");
                return;
            }
            
            Usuario usuario = gestor.obtenerUsuarioPorId(idUsuario);
            if (usuario == null) {
                System.out.println("Error: No existe un usuario con ese ID");
                return;
            }
            
            if (gestor.asignarTarea(idTarea, idUsuario)) {
                System.out.println("Tarea asignada exitosamente");
            } else {
                System.out.println("Error: No se pudo asignar la tarea");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Ingrese un número válido");
            scanner.nextLine();
        }
    }
    
    /**
     * Cambia el estado de una tarea.
     * 
     * Requisitos: 5.3, 5.4, 5.5, 11.4, 11.5
     */
    private static void cambiarEstado() {
        System.out.println("\n--- Cambiar Estado de Tarea ---");
        
        try {
            System.out.print("Ingrese ID de la tarea: ");
            int idTarea = scanner.nextInt();
            scanner.nextLine();
            
            Tarea tarea = gestor.obtenerTareaPorId(idTarea);
            if (tarea == null) {
                System.out.println("Error: No existe una tarea con ese ID");
                return;
            }
            
            System.out.println("\nEstados disponibles: POR_REALIZAR, EN_PROCESO, FINALIZADA");
            System.out.print("Ingrese nuevo estado: ");
            String estadoStr = scanner.nextLine();
            
            EstadoTarea nuevoEstado;
            try {
                nuevoEstado = EstadoTarea.fromString(estadoStr);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                return;
            }
            
            if (gestor.cambiarEstado(idTarea, nuevoEstado)) {
                System.out.println("Estado actualizado exitosamente");
            } else {
                System.out.println("Error: No se pudo cambiar el estado");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Ingrese un número válido");
            scanner.nextLine();
        }
    }
    
    /**
     * Consulta las tareas asignadas a un usuario específico.
     * 
     * Requisitos: 6.1, 6.2, 6.3, 6.4
     */
    private static void consultarTareasPorUsuario() {
        System.out.println("\n--- Consultar Tareas por Usuario ---");
        
        try {
            System.out.print("Ingrese ID del usuario: ");
            int idUsuario = scanner.nextInt();
            scanner.nextLine();
            
            Usuario usuario = gestor.obtenerUsuarioPorId(idUsuario);
            if (usuario == null) {
                System.out.println("Error: No existe un usuario con ese ID");
                return;
            }
            
            List<Tarea> tareas = gestor.obtenerTareasPorUsuario(idUsuario);
            if (tareas.isEmpty()) {
                System.out.println("No hay tareas asignadas a este usuario");
            } else {
                System.out.println("\nTareas del usuario " + usuario.getNombre() + ":");
                for (Tarea tarea : tareas) {
                    System.out.println(tarea);
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Ingrese un número válido");
            scanner.nextLine();
        }
    }
    
    /**
     * Filtra tareas por prioridad.
     * 
     * Requisitos: 7.1, 7.2, 7.3, 7.4
     */
    private static void filtrarPorPrioridad() {
        System.out.println("\n--- Filtrar Tareas por Prioridad ---");
        
        System.out.println("Prioridades disponibles: BAJA, MODERADA, ALTA");
        System.out.print("Ingrese prioridad: ");
        String prioridadStr = scanner.nextLine();
        
        Prioridad prioridad;
        try {
            prioridad = Prioridad.fromString(prioridadStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
        
        List<Tarea> tareas = gestor.filtrarTareasPorPrioridad(prioridad);
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas con esa prioridad");
        } else {
            System.out.println("\nTareas con prioridad " + prioridad + ":");
            for (Tarea tarea : tareas) {
                System.out.println(tarea);
            }
        }
    }
    
    /**
     * Filtra tareas por estado.
     * 
     * Requisitos: 8.1, 8.2, 8.3, 8.4
     */
    private static void filtrarPorEstado() {
        System.out.println("\n--- Filtrar Tareas por Estado ---");
        
        System.out.println("Estados disponibles: POR_REALIZAR, EN_PROCESO, FINALIZADA");
        System.out.print("Ingrese estado: ");
        String estadoStr = scanner.nextLine();
        
        EstadoTarea estado;
        try {
            estado = EstadoTarea.fromString(estadoStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
        
        List<Tarea> tareas = gestor.filtrarTareasPorEstado(estado);
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas con ese estado");
        } else {
            System.out.println("\nTareas con estado " + estado + ":");
            for (Tarea tarea : tareas) {
                System.out.println(tarea);
            }
        }
    }
    
    /**
     * Muestra todas las tareas del sistema.
     * 
     * Requisitos: 9.1, 9.4, 9.5
     */
    private static void mostrarTodasLasTareas() {
        System.out.println("\n--- Todas las Tareas ---");
        
        List<Tarea> tareas = gestor.obtenerTodasLasTareas();
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas en el sistema");
        } else {
            for (Tarea tarea : tareas) {
                System.out.println(tarea);
            }
        }
    }
    
    /**
     * Busca y muestra una tarea por su ID.
     * 
     * Requisitos: 9.2, 9.3, 9.4
     */
    private static void mostrarTareaPorId() {
        System.out.println("\n--- Buscar Tarea por ID ---");
        
        try {
            System.out.print("Ingrese ID de la tarea: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            Tarea tarea = gestor.obtenerTareaPorId(id);
            if (tarea == null) {
                System.out.println("Error: No existe una tarea con ese ID");
            } else {
                System.out.println("\n" + tarea);
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Ingrese un número válido");
            scanner.nextLine();
        }
    }
    
    /**
     * Muestra todos los usuarios del sistema.
     * 
     * Requisitos: 1.3, 1.4
     */
    private static void mostrarUsuarios() {
        System.out.println("\n--- Todos los Usuarios ---");
        
        List<Usuario> usuarios = gestor.obtenerTodosLosUsuarios();
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados en el sistema");
        } else {
            for (Usuario usuario : usuarios) {
                System.out.println(usuario);
            }
        }
    }
}
