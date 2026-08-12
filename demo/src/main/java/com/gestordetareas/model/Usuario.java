package com.gestordetareas.model;

/**
 * Representa un usuario del sistema de gestión de tareas.
 * 
 * Un usuario tiene un identificador único, nombre y correo electrónico.
 * Los usuarios pueden ser asignados como responsables de tareas.
 * 
 * Requisitos: 1.1, 1.2, 1.5, 13.1
 */
public class Usuario {
    
    private int id;
    private String nombre;
    private String correo;
    
    /**
     * Constructor con parámetros.
     * 
     * @param id Identificador único del usuario
     * @param nombre Nombre del usuario
     * @param correo Correo electrónico del usuario
     */
    public Usuario(int id, String nombre, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }
    
    /**
     * Obtiene el ID del usuario.
     * 
     * @return El identificador único del usuario
     */
    public int getId() {
        return id;
    }
    
    /**
     * Obtiene el nombre del usuario.
     * 
     * @return El nombre del usuario
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Establece el nombre del usuario.
     * 
     * @param nombre El nombre del usuario
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Obtiene el correo electrónico del usuario.
     * 
     * @return El correo electrónico del usuario
     */
    public String getCorreo() {
        return correo;
    }
    
    /**
     * Establece el correo electrónico del usuario.
     * 
     * @param correo El correo electrónico del usuario
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    /**
     * Retorna una representación en String del usuario con toda su información.
     * 
     * @return String con el ID, nombre y correo del usuario
     */
    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' +
                '}';
    }
}
