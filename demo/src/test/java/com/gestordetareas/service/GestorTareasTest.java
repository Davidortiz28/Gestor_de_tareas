package com.gestordetareas.service;

import com.gestordetareas.model.EstadoTarea;
import com.gestordetareas.model.Prioridad;
import com.gestordetareas.model.Tarea;
import com.gestordetareas.model.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase GestorTareas.
 * 
 * Valida la estructura base: atributos, contadores y constructor.
 */
public class GestorTareasTest {
    
    private GestorTareas gestor;
    
    @BeforeEach
    public void setUp() {
        gestor = new GestorTareas();
    }
    
    /**
     * Verifica que el constructor inicializa correctamente el GestorTareas
     * con listas vacías de usuarios y tareas.
     * 
     * Valida requisitos: 1.2, 2.3, 12.1, 12.2, 12.5
     */
    @Test
    public void testConstructorInicializaListasVacias() {
        // El constructor debe crear un gestor sin errores
        GestorTareas nuevoGestor = new GestorTareas();
        assertNotNull(nuevoGestor, "El gestor debe ser creado correctamente");
        
        // Verificar que las listas están inicializadas vacías
        assertEquals(0, nuevoGestor.obtenerTodosLosUsuarios().size(), 
            "La lista de usuarios debe estar vacía al inicio");
    }
    
    /**
     * Verifica que el gestor puede ser instanciado múltiples veces
     * de forma independiente.
     * 
     * Valida requisitos: 12.1, 12.2, 12.5
     */
    @Test
    public void testMultiplesInstancias() {
        GestorTareas gestor1 = new GestorTareas();
        GestorTareas gestor2 = new GestorTareas();
        
        assertNotNull(gestor1, "Primera instancia debe ser creada");
        assertNotNull(gestor2, "Segunda instancia debe ser creada");
        assertNotSame(gestor1, gestor2, "Las instancias deben ser diferentes");
    }

    @Test
    public void testRegistrarUsuarioAsignaIdsSecuenciales() {
        Usuario primerUsuario = gestor.registrarUsuario("Ana", "ana@example.com");
        Usuario segundoUsuario = gestor.registrarUsuario("Carlos", "carlos@example.com");

        assertAll(
            () -> assertEquals(1, primerUsuario.getId()),
            () -> assertEquals(2, segundoUsuario.getId()),
            () -> assertEquals(segundoUsuario, gestor.obtenerUsuarioPorId(2)),
            () -> assertThrows(IllegalArgumentException.class,
                () -> gestor.registrarUsuario("   ", "correo@example.com"))
        );
    }

    @Test
    public void testCrearTareaConEstadoInicialPorRealizar() {
        Tarea tarea = gestor.crearTarea(
            "Preparar informe", "Redactar el informe semanal", Prioridad.ALTA);

        assertAll(
            () -> assertNotNull(tarea),
            () -> assertEquals(1, tarea.getId()),
            () -> assertEquals(Prioridad.ALTA, tarea.getPrioridad()),
            () -> assertEquals(EstadoTarea.POR_REALIZAR, tarea.getEstado()),
            () -> assertNull(tarea.getUsuarioAsignado()),
            () -> assertNull(gestor.crearTarea("", "Descripción", Prioridad.BAJA))
        );
    }

    @Test
    public void testAsignarReasignarYActualizarEstadoTarea() {
        Usuario ana = gestor.registrarUsuario("Ana", "ana@example.com");
        Usuario carlos = gestor.registrarUsuario("Carlos", "carlos@example.com");
        Tarea tarea = gestor.crearTarea("Crear menú", "Implementar opciones", Prioridad.MODERADA);

        assertTrue(gestor.asignarTarea(tarea.getId(), ana.getId()));
        assertTrue(gestor.asignarTarea(tarea.getId(), carlos.getId()));
        assertTrue(gestor.cambiarEstado(tarea.getId(), EstadoTarea.EN_PROCESO));

        assertAll(
            () -> assertEquals(carlos, tarea.getUsuarioAsignado()),
            () -> assertEquals(EstadoTarea.EN_PROCESO, tarea.getEstado()),
            () -> assertFalse(gestor.asignarTarea(99, ana.getId())),
            () -> assertFalse(gestor.asignarTarea(tarea.getId(), 99)),
            () -> assertFalse(gestor.cambiarEstado(99, EstadoTarea.FINALIZADA))
        );
    }

    @Test
    public void testFiltrarTareasPorUsuarioPrioridadYEstado() {
        Usuario ana = gestor.registrarUsuario("Ana", "ana@example.com");
        Tarea tareaAlta = gestor.crearTarea("Corregir error", "Resolver fallo", Prioridad.ALTA);
        Tarea tareaBaja = gestor.crearTarea("Actualizar README", "Documentar proyecto", Prioridad.BAJA);
        gestor.asignarTarea(tareaAlta.getId(), ana.getId());
        gestor.cambiarEstado(tareaAlta.getId(), EstadoTarea.EN_PROCESO);

        List<Tarea> tareasDeAna = gestor.obtenerTareasPorUsuario(ana.getId());
        List<Tarea> tareasAlta = gestor.filtrarTareasPorPrioridad(Prioridad.ALTA);
        List<Tarea> tareasEnProceso = gestor.filtrarTareasPorEstado(EstadoTarea.EN_PROCESO);

        assertAll(
            () -> assertEquals(List.of(tareaAlta), tareasDeAna),
            () -> assertEquals(List.of(tareaAlta), tareasAlta),
            () -> assertEquals(List.of(tareaAlta), tareasEnProceso),
            () -> assertEquals(List.of(tareaBaja), gestor.filtrarTareasPorPrioridad(Prioridad.BAJA))
        );
    }
}
