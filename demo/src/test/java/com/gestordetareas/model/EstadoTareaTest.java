package com.gestordetareas.model;

/**
 * Pruebas unitarias para el enum EstadoTarea
 */
public class EstadoTareaTest {
    
    public static void main(String[] args) {
        System.out.println("=== Iniciando pruebas de EstadoTarea ===\n");
        
        int testsEjecutados = 0;
        int testsPasados = 0;
        
        // Test 1: Valores del enum
        testsEjecutados++;
        System.out.println("Test 1: Verificar que existen los tres valores del enum");
        try {
            EstadoTarea porRealizar = EstadoTarea.POR_REALIZAR;
            EstadoTarea enProceso = EstadoTarea.EN_PROCESO;
            EstadoTarea finalizada = EstadoTarea.FINALIZADA;
            
            if (porRealizar != null && enProceso != null && finalizada != null) {
                System.out.println("✓ PASADO: Los tres valores existen");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: Algún valor es null");
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: " + e.getMessage());
        }
        System.out.println();
        
        // Test 2: fromString() con mayúsculas
        testsEjecutados++;
        System.out.println("Test 2: fromString() con valores en mayúsculas");
        try {
            EstadoTarea estado1 = EstadoTarea.fromString("POR_REALIZAR");
            EstadoTarea estado2 = EstadoTarea.fromString("EN_PROCESO");
            EstadoTarea estado3 = EstadoTarea.fromString("FINALIZADA");
            
            if (estado1 == EstadoTarea.POR_REALIZAR && 
                estado2 == EstadoTarea.EN_PROCESO && 
                estado3 == EstadoTarea.FINALIZADA) {
                System.out.println("✓ PASADO: fromString() funciona con mayúsculas");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: Los valores no coinciden");
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: " + e.getMessage());
        }
        System.out.println();
        
        // Test 3: fromString() con minúsculas
        testsEjecutados++;
        System.out.println("Test 3: fromString() con valores en minúsculas");
        try {
            EstadoTarea estado = EstadoTarea.fromString("por_realizar");
            if (estado == EstadoTarea.POR_REALIZAR) {
                System.out.println("✓ PASADO: fromString() ignora case sensitivity");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: El valor no coincide");
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: " + e.getMessage());
        }
        System.out.println();
        
        // Test 4: fromString() con espacios
        testsEjecutados++;
        System.out.println("Test 4: fromString() con espacios alrededor");
        try {
            EstadoTarea estado = EstadoTarea.fromString("  EN_PROCESO  ");
            if (estado == EstadoTarea.EN_PROCESO) {
                System.out.println("✓ PASADO: fromString() maneja espacios correctamente");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: El valor no coincide");
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: " + e.getMessage());
        }
        System.out.println();
        
        // Test 5: fromString() con valor inválido
        testsEjecutados++;
        System.out.println("Test 5: fromString() con valor inválido debe lanzar excepción");
        try {
            EstadoTarea estado = EstadoTarea.fromString("INVALIDO");
            System.out.println("✗ FALLADO: No se lanzó la excepción esperada");
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("Estado inválido")) {
                System.out.println("✓ PASADO: Se lanzó IllegalArgumentException con mensaje apropiado");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: Mensaje de excepción incorrecto: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: Tipo de excepción incorrecto: " + e.getClass().getName());
        }
        System.out.println();
        
        // Test 6: fromString() con null
        testsEjecutados++;
        System.out.println("Test 6: fromString() con null debe lanzar excepción");
        try {
            EstadoTarea estado = EstadoTarea.fromString(null);
            System.out.println("✗ FALLADO: No se lanzó la excepción esperada");
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("nulo")) {
                System.out.println("✓ PASADO: Se lanzó IllegalArgumentException para null");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: Mensaje de excepción incorrecto: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: Tipo de excepción incorrecto: " + e.getClass().getName());
        }
        System.out.println();
        
        // Test 7: fromString() con string vacío
        testsEjecutados++;
        System.out.println("Test 7: fromString() con string vacío debe lanzar excepción");
        try {
            EstadoTarea estado = EstadoTarea.fromString("   ");
            System.out.println("✗ FALLADO: No se lanzó la excepción esperada");
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("vacío")) {
                System.out.println("✓ PASADO: Se lanzó IllegalArgumentException para string vacío");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: Mensaje de excepción incorrecto: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: Tipo de excepción incorrecto: " + e.getClass().getName());
        }
        System.out.println();
        
        // Resumen
        System.out.println("=== Resumen de pruebas ===");
        System.out.println("Tests ejecutados: " + testsEjecutados);
        System.out.println("Tests pasados: " + testsPasados);
        System.out.println("Tests fallados: " + (testsEjecutados - testsPasados));
        
        if (testsEjecutados == testsPasados) {
            System.out.println("\n✓ TODOS LOS TESTS PASARON");
            System.exit(0);
        } else {
            System.out.println("\n✗ ALGUNOS TESTS FALLARON");
            System.exit(1);
        }
    }
}
