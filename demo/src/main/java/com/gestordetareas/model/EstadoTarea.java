package com.gestordetareas.model;

/**
 * Enumeración que representa los estados del ciclo de vida de una tarea.
 * Permite rastrear el progreso de las tareas desde su creación hasta su finalización.
 */
public enum EstadoTarea {
    /**
     * Tarea pendiente - aún no se ha iniciado el trabajo
     */
    POR_REALIZAR,
    
    /**
     * Tarea en desarrollo - el trabajo está en progreso
     */
    EN_PROCESO,
    
    /**
     * Tarea completada - el trabajo ha sido finalizado
     */
    FINALIZADA;
    
    /**
     * Convierte un string a su correspondiente valor de EstadoTarea.
     * Realiza parsing seguro ignorando mayúsculas/minúsculas.
     * 
     * @param valor el string a convertir (por ejemplo: "por_realizar", "EN_PROCESO", "Finalizada")
     * @return el valor de EstadoTarea correspondiente
     * @throws IllegalArgumentException si el valor no corresponde a ningún estado válido
     */
    public static EstadoTarea fromString(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El valor de estado no puede ser nulo o vacío");
        }
        
        try {
            return EstadoTarea.valueOf(valor.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                "Estado inválido: '" + valor + "'. Los valores válidos son: POR_REALIZAR, EN_PROCESO, FINALIZADA"
            );
        }
    }
}
