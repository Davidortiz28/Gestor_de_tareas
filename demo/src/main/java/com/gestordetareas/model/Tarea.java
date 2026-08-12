package com.gestordetareas.model;

/**
 * Representa una tarea del sistema de gestión de tareas.
 * 
 * Una tarea tiene un identificador único, título, descripción, prioridad,
 * estado y puede tener un usuario asignado como responsable.
 * 
 * Requisitos: 2.1, 2.4, 2.6, 9.4, 13.2
 */
public class Tarea {
    
    private int id;
    private String titulo;
    private String descripcion;
    private Prioridad prioridad;
    private EstadoTarea estado;
    private Usuario usuarioAsignado;
    
    /**
     * Constructor con todos los parámetros excepto usuarioAsignado.
     * El usuario asignado puede establecerse posteriormente mediante el setter.
     * 
     * @param id Identificador único de la tarea
     * @param titulo Título de la tarea
     * @param descripcion Descripción detallada de la tarea
     * @param prioridad Nivel de prioridad de la tarea (BAJA, MODERADA, ALTA)
     * @param estado Estado actual de la tarea (POR_REALIZAR, EN_PROCESO, FINALIZADA)
     */
    public Tarea(int id, String titulo, String descripcion, Prioridad prioridad, EstadoTarea estado) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.estado = estado;
        this.usuarioAsignado = null;
    }
    
    /**
     * Obtiene el ID de la tarea.
     * El ID es inmutable y no puede ser modificado después de la creación.
     * 
     * @return El identificador único de la tarea
     */
    public int getId() {
        return id;
    }
    
    /**
     * Obtiene el título de la tarea.
     * 
     * @return El título de la tarea
     */
    public String getTitulo() {
        return titulo;
    }
    
    /**
     * Establece el título de la tarea.
     * 
     * @param titulo El título de la tarea
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    /**
     * Obtiene la descripción de la tarea.
     * 
     * @return La descripción detallada de la tarea
     */
    public String getDescripcion() {
        return descripcion;
    }
    
    /**
     * Establece la descripción de la tarea.
     * 
     * @param descripcion La descripción detallada de la tarea
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    /**
     * Obtiene la prioridad de la tarea.
     * 
     * @return El nivel de prioridad de la tarea
     */
    public Prioridad getPrioridad() {
        return prioridad;
    }
    
    /**
     * Establece la prioridad de la tarea.
     * 
     * @param prioridad El nivel de prioridad de la tarea
     */
    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }
    
    /**
     * Obtiene el estado actual de la tarea.
     * 
     * @return El estado de la tarea
     */
    public EstadoTarea getEstado() {
        return estado;
    }
    
    /**
     * Establece el estado de la tarea.
     * 
     * @param estado El nuevo estado de la tarea
     */
    public void setEstado(EstadoTarea estado) {
        this.estado = estado;
    }
    
    /**
     * Obtiene el usuario asignado a la tarea.
     * 
     * @return El usuario asignado o null si no hay usuario asignado
     */
    public Usuario getUsuarioAsignado() {
        return usuarioAsignado;
    }
    
    /**
     * Establece el usuario asignado a la tarea.
     * 
     * @param usuarioAsignado El usuario responsable de la tarea (puede ser null)
     */
    public void setUsuarioAsignado(Usuario usuarioAsignado) {
        this.usuarioAsignado = usuarioAsignado;
    }
    
    /**
     * Retorna una representación en String de la tarea con toda su información
     * incluyendo el usuario asignado si existe.
     * 
     * @return String con toda la información de la tarea
     */
    @Override
    public String toString() {
        String usuarioInfo = (usuarioAsignado != null) 
            ? "Usuario{id=" + usuarioAsignado.getId() + ", nombre='" + usuarioAsignado.getNombre() + "'}"
            : "Sin asignar";
        
        return "Tarea{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", prioridad=" + prioridad +
                ", estado=" + estado +
                ", usuarioAsignado=" + usuarioInfo +
                '}';
    }
}
