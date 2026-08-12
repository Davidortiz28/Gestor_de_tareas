package com.gestordetareas.service;

import com.gestordetareas.model.Usuario;
import com.gestordetareas.model.Tarea;
import com.gestordetareas.model.Prioridad;
import com.gestordetareas.model.EstadoTarea;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase central de gestión del sistema de tareas.
 * 
 * Administra las colecciones de usuarios y tareas, genera IDs únicos,
 * y proporciona operaciones CRUD, validaciones y capacidades de búsqueda.
 * 
 * Requisitos: 1.2, 2.3, 12.1, 12.2, 12.5, 13.5
 */
public class GestorTareas {
    
    /**
     * Colección que almacena todos los usuarios del sistema.
     */
    private ArrayList<Usuario> usuarios;
    
    /**
     * Colección que almacena todas las tareas del sistema.
     */
    private ArrayList<Tarea> tareas;
    
    /**
     * Contador para generar IDs únicos de usuarios.
     */
    private int contadorUsuarios = 0;
    
    /**
     * Contador para generar IDs únicos de tareas.
     */
    private int contadorTareas = 0;
    
    /**
     * Constructor que inicializa las colecciones vacías.
     * El sistema comienza sin usuarios ni tareas registrados.
     */
    public GestorTareas() {
        this.usuarios = new ArrayList<>();
        this.tareas = new ArrayList<>();
    }
    
    /**
     * Registra un nuevo usuario en el sistema.
     * 
     * Valida que el nombre no sea null o vacío, asigna un ID único
     * incrementando el contador, crea el usuario y lo agrega a la lista.
     * 
     * @param nombre Nombre del usuario (no puede ser null o vacío)
     * @param correo Correo electrónico del usuario
     * @return El usuario creado con su ID asignado
     * @throws IllegalArgumentException si el nombre es null o vacío
     * 
     * Requisitos: 1.1, 1.2, 1.5, 1.6, 1.7
     */
    public Usuario registrarUsuario(String nombre, String correo) {
        // Validar que nombre no sea null o vacío
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser null o vacío");
        }
        
        // Incrementar contadorUsuarios y asignar como id
        contadorUsuarios++;
        int id = contadorUsuarios;
        
        // Crear nuevo Usuario con id, nombre y correo
        Usuario usuario = new Usuario(id, nombre, correo);
        
        // Agregar usuario a la lista usuarios
        usuarios.add(usuario);
        
        // Retornar el usuario creado
        return usuario;
    }
    
    /**
     * Obtiene un usuario por su ID.
     * 
     * Busca en la lista de usuarios y retorna el usuario si existe.
     * 
     * @param id ID del usuario a buscar
     * @return El usuario encontrado o null si no existe
     * 
     * Requisitos: 1.1, 1.2, 1.5, 1.6, 1.7
     */
    public Usuario obtenerUsuarioPorId(int id) {
        // Buscar usuario por id en la lista usuarios
        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }
        // Retornar null si no existe
        return null;
    }
    
    /**
     * Obtiene todos los usuarios registrados en el sistema.
     * 
     * Retorna una copia de la lista de usuarios para evitar modificaciones externas.
     * 
     * @return Lista con todos los usuarios registrados
     * 
     * Requisitos: 1.1, 1.2, 1.5, 1.6, 1.7
     */
    public List<Usuario> obtenerTodosLosUsuarios() {
        // Retornar copia de la lista usuarios
        return new ArrayList<>(usuarios);
    }
    
    /**
     * Crea una nueva tarea en el sistema.
     * 
     * Valida que todos los campos requeridos no sean null o vacíos,
     * asigna un ID único incrementando el contador, crea la tarea
     * y la agrega a la lista.
     * 
     * @param titulo Título de la tarea (no puede ser null o vacío)
     * @param descripcion Descripción de la tarea (no puede ser null)
     * @param prioridad Prioridad de la tarea (no puede ser null)
     * @param estado Estado inicial de la tarea (no puede ser null)
     * @return La tarea creada con su ID asignado o null si las validaciones fallan
     * 
     * Requisitos: 2.1, 2.2, 2.3, 2.4, 2.5, 2.6
     */
    public Tarea crearTarea(String titulo, String descripcion, 
                           com.gestordetareas.model.Prioridad prioridad, 
                           com.gestordetareas.model.EstadoTarea estado) {
        // Validar que titulo no sea null y no esté vacío
        if (titulo == null || titulo.trim().isEmpty()) {
            return null;
        }
        
        // Validar que descripcion no sea null
        if (descripcion == null) {
            return null;
        }
        
        // Validar que prioridad no sea null
        if (prioridad == null) {
            return null;
        }
        
        // Validar que estado no sea null
        if (estado == null) {
            return null;
        }
        
        // Incrementar contadorTareas y asignar como id
        contadorTareas++;
        int id = contadorTareas;
        
        // Crear nueva Tarea
        Tarea tarea = new Tarea(id, titulo, descripcion, prioridad, estado);
        
        // Agregar tarea a la lista tareas
        tareas.add(tarea);
        
        // Retornar la tarea creada
        return tarea;
    }

    /**
     * Crea una tarea nueva con el estado inicial POR_REALIZAR.
     *
     * @param titulo Título de la tarea
     * @param descripcion Descripción de la tarea
     * @param prioridad Prioridad de la tarea
     * @return La tarea creada o null si los datos no son válidos
     */
    public Tarea crearTarea(String titulo, String descripcion, Prioridad prioridad) {
        return crearTarea(titulo, descripcion, prioridad, EstadoTarea.POR_REALIZAR);
    }
    
    /**
     * Obtiene una tarea por su ID.
     * 
     * Busca en la lista de tareas y retorna la tarea si existe.
     * 
     * @param id ID de la tarea a buscar
     * @return La tarea encontrada o null si no existe
     * 
     * Requisitos: 2.1, 2.2, 2.3, 2.4, 2.5, 2.6
     */
    public Tarea obtenerTareaPorId(int id) {
        // Buscar tarea por id en la lista tareas
        for (Tarea tarea : tareas) {
            if (tarea.getId() == id) {
                return tarea;
            }
        }
        // Retornar null si no existe
        return null;
    }
    
    /**
     * Obtiene todas las tareas registradas en el sistema.
     * 
     * Retorna una copia de la lista de tareas para evitar modificaciones externas.
     * 
     * @return Lista con todas las tareas registradas
     * 
     * Requisitos: 2.1, 2.2, 2.3, 2.4, 2.5, 2.6
     */
    public List<Tarea> obtenerTodasLasTareas() {
        // Retornar copia de la lista tareas
        return new ArrayList<>(tareas);
    }
    
    /**
     * Asigna una tarea a un usuario específico.
     * 
     * Busca la tarea y el usuario por sus IDs. Si ambos existen,
     * asigna el usuario a la tarea.
     * 
     * @param idTarea ID de la tarea a asignar
     * @param idUsuario ID del usuario responsable
     * @return true si la asignación fue exitosa, false si no existe la tarea o el usuario
     * 
     * Requisitos: 3.1, 3.2, 3.3, 3.4
     */
    public boolean asignarTarea(int idTarea, int idUsuario) {
        // Buscar la tarea
        Tarea tarea = obtenerTareaPorId(idTarea);
        if (tarea == null) {
            return false;
        }
        
        // Buscar el usuario
        Usuario usuario = obtenerUsuarioPorId(idUsuario);
        if (usuario == null) {
            return false;
        }
        
        // Asignar el usuario a la tarea
        tarea.setUsuarioAsignado(usuario);
        return true;
    }
    
    /**
     * Cambia el estado de una tarea.
     * 
     * Busca la tarea por su ID y actualiza su estado.
     * 
     * @param idTarea ID de la tarea
     * @param nuevoEstado Nuevo estado de la tarea
     * @return true si el cambio fue exitoso, false si no existe la tarea o el estado es null
     * 
     * Requisitos: 5.3, 5.4
     */
    public boolean cambiarEstado(int idTarea, com.gestordetareas.model.EstadoTarea nuevoEstado) {
        // Buscar la tarea
        Tarea tarea = obtenerTareaPorId(idTarea);
        if (tarea == null) {
            return false;
        }
        
        // Validar que nuevoEstado no sea null
        if (nuevoEstado == null) {
            return false;
        }
        
        // Actualizar el estado
        tarea.setEstado(nuevoEstado);
        return true;
    }
    
    /**
     * Obtiene todas las tareas asignadas a un usuario específico.
     * 
     * @param idUsuario ID del usuario
     * @return Lista de tareas asignadas al usuario (vacía si no tiene tareas)
     * 
     * Requisitos: 6.1, 6.4, 7.1, 7.4, 8.1, 8.4
     */
    public List<Tarea> obtenerTareasPorUsuario(int idUsuario) {
        List<Tarea> resultado = new ArrayList<>();
        
        for (Tarea tarea : tareas) {
            if (tarea.getUsuarioAsignado() != null && 
                tarea.getUsuarioAsignado().getId() == idUsuario) {
                resultado.add(tarea);
            }
        }
        
        return resultado;
    }
    
    /**
     * Filtra tareas por prioridad.
     * 
     * @param prioridad Prioridad a filtrar
     * @return Lista de tareas con la prioridad especificada
     * 
     * Requisitos: 6.1, 6.4, 7.1, 7.4, 8.1, 8.4
     */
    public List<Tarea> filtrarTareasPorPrioridad(com.gestordetareas.model.Prioridad prioridad) {
        List<Tarea> resultado = new ArrayList<>();
        
        for (Tarea tarea : tareas) {
            if (tarea.getPrioridad() == prioridad) {
                resultado.add(tarea);
            }
        }
        
        return resultado;
    }
    
    /**
     * Filtra tareas por estado.
     * 
     * @param estado Estado a filtrar
     * @return Lista de tareas con el estado especificado
     * 
     * Requisitos: 6.1, 6.4, 7.1, 7.4, 8.1, 8.4
     */
    public List<Tarea> filtrarTareasPorEstado(com.gestordetareas.model.EstadoTarea estado) {
        List<Tarea> resultado = new ArrayList<>();
        
        for (Tarea tarea : tareas) {
            if (tarea.getEstado() == estado) {
                resultado.add(tarea);
            }
        }
        
        return resultado;
    }
}
