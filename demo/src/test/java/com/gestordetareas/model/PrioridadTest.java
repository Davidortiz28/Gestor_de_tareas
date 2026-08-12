package com.gestordetareas.model;

/**
 * Tests unitarios para la enumeración Prioridad.
 * Verifica el parsing seguro de strings y el manejo de excepciones.
 */
public class PrioridadTest {
    
    public static void main(String[] args) {
        System.out.println("Ejecutando tests para Prioridad...\n");
        
        int passed = 0;
        int failed = 0;
        
        // Test 1: Parsing de valores válidos en mayúsculas
        try {
            assert Prioridad.fromString("BAJA") == Prioridad.BAJA;
            assert Prioridad.fromString("MODERADA") == Prioridad.MODERADA;
            assert Prioridad.fromString("ALTA") == Prioridad.ALTA;
            System.out.println("✓ Test 1 passed: Parsing de valores válidos en mayúsculas");
            passed++;
        } catch (AssertionError | Exception e) {
            System.out.println("✗ Test 1 failed: " + e.getMessage());
            failed++;
        }
        
        // Test 2: Parsing case-insensitive (minúsculas)
        try {
            assert Prioridad.fromString("baja") == Prioridad.BAJA;
            assert Prioridad.fromString("moderada") == Prioridad.MODERADA;
            assert Prioridad.fromString("alta") == Prioridad.ALTA;
            System.out.println("✓ Test 2 passed: Parsing case-insensitive (minúsculas)");
            passed++;
        } catch (AssertionError | Exception e) {
            System.out.println("✗ Test 2 failed: " + e.getMessage());
            failed++;
        }
        
        // Test 3: Parsing case-insensitive (mixed case)
        try {
            assert Prioridad.fromString("Baja") == Prioridad.BAJA;
            assert Prioridad.fromString("MoDeRaDa") == Prioridad.MODERADA;
            assert Prioridad.fromString("AlTa") == Prioridad.ALTA;
            System.out.println("✓ Test 3 passed: Parsing case-insensitive (mixed case)");
            passed++;
        } catch (AssertionError | Exception e) {
            System.out.println("✗ Test 3 failed: " + e.getMessage());
            failed++;
        }
        
        // Test 4: Parsing con espacios al inicio y final
        try {
            assert Prioridad.fromString("  BAJA  ") == Prioridad.BAJA;
            assert Prioridad.fromString(" moderada ") == Prioridad.MODERADA;
            System.out.println("✓ Test 4 passed: Parsing con espacios al inicio y final");
            passed++;
        } catch (AssertionError | Exception e) {
            System.out.println("✗ Test 4 failed: " + e.getMessage());
            failed++;
        }
        
        // Test 5: Valor inválido lanza IllegalArgumentException
        try {
            Prioridad.fromString("INVALIDA");
            System.out.println("✗ Test 5 failed: Debió lanzar IllegalArgumentException para valor inválido");
            failed++;
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("Prioridad inválida")) {
                System.out.println("✓ Test 5 passed: IllegalArgumentException para valor inválido");
                passed++;
            } else {
                System.out.println("✗ Test 5 failed: Mensaje de error incorrecto: " + e.getMessage());
                failed++;
            }
        }
        
        // Test 6: Valor null lanza IllegalArgumentException
        try {
            Prioridad.fromString(null);
            System.out.println("✗ Test 6 failed: Debió lanzar IllegalArgumentException para null");
            failed++;
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("no puede ser nulo")) {
                System.out.println("✓ Test 6 passed: IllegalArgumentException para null");
                passed++;
            } else {
                System.out.println("✗ Test 6 failed: Mensaje de error incorrecto: " + e.getMessage());
                failed++;
            }
        }
        
        // Test 7: String vacío lanza IllegalArgumentException
        try {
            Prioridad.fromString("");
            System.out.println("✗ Test 7 failed: Debió lanzar IllegalArgumentException para string vacío");
            failed++;
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("no puede ser nulo")) {
                System.out.println("✓ Test 7 passed: IllegalArgumentException para string vacío");
                passed++;
            } else {
                System.out.println("✗ Test 7 failed: Mensaje de error incorrecto: " + e.getMessage());
                failed++;
            }
        }
        
        // Test 8: String con solo espacios lanza IllegalArgumentException
        try {
            Prioridad.fromString("   ");
            System.out.println("✗ Test 8 failed: Debió lanzar IllegalArgumentException para string con solo espacios");
            failed++;
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("no puede ser nulo")) {
                System.out.println("✓ Test 8 passed: IllegalArgumentException para string con solo espacios");
                passed++;
            } else {
                System.out.println("✗ Test 8 failed: Mensaje de error incorrecto: " + e.getMessage());
                failed++;
            }
        }
        
        // Resumen
        System.out.println("\n========================================");
        System.out.println("Tests ejecutados: " + (passed + failed));
        System.out.println("Tests exitosos: " + passed);
        System.out.println("Tests fallidos: " + failed);
        System.out.println("========================================");
        
        if (failed > 0) {
            System.exit(1);
        }
    }
}
