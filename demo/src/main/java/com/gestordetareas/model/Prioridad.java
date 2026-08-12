package com.gestordetareas.model;

/**
 * Enumeración que representa los niveles de prioridad de una tarea.
 * Permite establecer la urgencia con que debe ser atendida una tarea.
 */
public enum Prioridad {
    /**
     * Prioridad baja - tareas que pueden esperar
     */
    BAJA,
    
    /**
     * Prioridad moderada - tareas con urgencia media
     */
    MODERADA,
    
    /**
     * Prioridad alta - tareas urgentes que requieren atención inmediata
     */
    ALTA;
    
    /**
     * Convierte un string a su correspondiente valor de Prioridad.
     * Realiza parsing seguro ignorando mayúsculas/minúsculas.
     * 
     * @param valor el string a convertir (por ejemplo: "alta", "BAJA", "Moderada")
     * @return el valor de Prioridad correspondiente
     * @throws IllegalArgumentException si el valor no corresponde a ninguna prioridad válida
     */
    public static Prioridad fromString(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El valor de prioridad no puede ser nulo o vacío");
        }
        
        try {
            return Prioridad.valueOf(valor.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                "Prioridad inválida: '" + valor + "'. Los valores válidos son: BAJA, MODERADA, ALTA"
            );
        }
    }
}
