package com.gestordetareas.model;

/**
 * Pruebas unitarias para la clase Usuario
 * 
 * Valida: Requisitos 1.1, 1.5, 13.1
 */
public class UsuarioTest {
    
    public static void main(String[] args) {
        System.out.println("=== Iniciando pruebas de Usuario ===\n");
        
        int testsEjecutados = 0;
        int testsPasados = 0;
        
        // Test 1: Constructor con parámetros
        testsEjecutados++;
        System.out.println("Test 1: Constructor con parámetros crea usuario correctamente");
        try {
            Usuario usuario = new Usuario(1, "Juan Pérez", "juan.perez@example.com");
            
            if (usuario.getId() == 1 && 
                "Juan Pérez".equals(usuario.getNombre()) && 
                "juan.perez@example.com".equals(usuario.getCorreo())) {
                System.out.println("✓ PASADO: Usuario creado correctamente con todos los atributos");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: Los atributos no coinciden");
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: " + e.getMessage());
        }
        System.out.println();
        
        // Test 2: Getters funcionan correctamente
        testsEjecutados++;
        System.out.println("Test 2: Getters devuelven los valores correctos");
        try {
            Usuario usuario = new Usuario(2, "María García", "maria.garcia@example.com");
            
            if (usuario.getId() == 2 && 
                "María García".equals(usuario.getNombre()) && 
                "maria.garcia@example.com".equals(usuario.getCorreo())) {
                System.out.println("✓ PASADO: Todos los getters funcionan correctamente");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: Algún getter no devuelve el valor esperado");
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: " + e.getMessage());
        }
        System.out.println();
        
        // Test 3: setNombre modifica el nombre
        testsEjecutados++;
        System.out.println("Test 3: setNombre modifica el nombre del usuario");
        try {
            Usuario usuario = new Usuario(3, "Carlos Ruiz", "carlos.ruiz@example.com");
            usuario.setNombre("Carlos Rodríguez");
            
            if ("Carlos Rodríguez".equals(usuario.getNombre()) &&
                usuario.getId() == 3 &&
                "carlos.ruiz@example.com".equals(usuario.getCorreo())) {
                System.out.println("✓ PASADO: setNombre modifica solo el nombre");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: setNombre no funciona correctamente");
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: " + e.getMessage());
        }
        System.out.println();
        
        // Test 4: setCorreo modifica el correo
        testsEjecutados++;
        System.out.println("Test 4: setCorreo modifica el correo del usuario");
        try {
            Usuario usuario = new Usuario(4, "Ana Martínez", "ana.martinez@example.com");
            usuario.setCorreo("ana.m@newdomain.com");
            
            if ("ana.m@newdomain.com".equals(usuario.getCorreo()) &&
                usuario.getId() == 4 &&
                "Ana Martínez".equals(usuario.getNombre())) {
                System.out.println("✓ PASADO: setCorreo modifica solo el correo");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: setCorreo no funciona correctamente");
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: " + e.getMessage());
        }
        System.out.println();
        
        // Test 5: ID es inmutable (no existe setId)
        testsEjecutados++;
        System.out.println("Test 5: ID es inmutable después de la creación");
        try {
            Usuario usuario = new Usuario(5, "Pedro Sánchez", "pedro.sanchez@example.com");
            int idOriginal = usuario.getId();
            
            // Intentar usar setId debería fallar en compilación
            // No podemos llamar a setId() porque no existe
            
            usuario.setNombre("Pedro González");
            usuario.setCorreo("pedro.g@example.com");
            
            if (usuario.getId() == idOriginal && usuario.getId() == 5) {
                System.out.println("✓ PASADO: El ID permanece inmutable");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: El ID cambió");
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: " + e.getMessage());
        }
        System.out.println();
        
        // Test 6: toString() formato correcto
        testsEjecutados++;
        System.out.println("Test 6: toString() devuelve el formato correcto");
        try {
            Usuario usuario = new Usuario(6, "Laura Fernández", "laura.fernandez@example.com");
            String resultado = usuario.toString();
            String esperado = "Usuario{id=6, nombre='Laura Fernández', correo='laura.fernandez@example.com'}";
            
            if (esperado.equals(resultado)) {
                System.out.println("✓ PASADO: toString() devuelve el formato correcto");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: Formato incorrecto");
                System.out.println("  Esperado: " + esperado);
                System.out.println("  Obtenido: " + resultado);
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: " + e.getMessage());
        }
        System.out.println();
        
        // Test 7: toString() contiene todos los campos
        testsEjecutados++;
        System.out.println("Test 7: toString() contiene todos los campos");
        try {
            Usuario usuario = new Usuario(7, "Roberto Díaz", "roberto.diaz@example.com");
            String resultado = usuario.toString();
            
            if (resultado.contains("id=7") && 
                resultado.contains("nombre='Roberto Díaz'") && 
                resultado.contains("correo='roberto.diaz@example.com'")) {
                System.out.println("✓ PASADO: toString() contiene todos los campos");
                testsPasados++;
            } else {
                System.out.println("✗ FALLADO: toString() no contiene todos los campos");
                System.out.println("  Resultado: " + resultado);
            }
        } catch (Exception e) {
            System.out.println("✗ FALLADO: " + e.getMessage());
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
