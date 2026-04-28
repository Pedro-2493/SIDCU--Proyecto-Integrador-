package com.example;


/**
 * Clase principal de SIDCU.
 * Demuestra las relaciones del diagrama de clases.
 */

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  SIDCU - Simulador de Carreras Uni     ");
        System.out.println("========================================\n");

        // 1. Crear Carreras
        Carrera carrera1 = new Carrera(1, "Ingeniería de Sistemas", "Tecnología", 10, "Pregrado");
        Carrera carrera2 = new Carrera(2, "Administración de Empresas", "Negocios", 8, "Pregrado");
        Carrera carrera3 = new Carrera(3, "Diseño Gráfico", "Arte", 6, "Tecnólogo");

        // 2. Crear Universidad y ofrecerle carreras (relación 1 a *)
        Universidad universidad = new Universidad(1, "Universidad CESDE", "Medellín", "Privada");
        universidad.ofrecerCarrera(carrera1);
        universidad.ofrecerCarrera(carrera2);
        universidad.ofrecerCarrera(carrera3);

        System.out.println();

        // 3. Mostrar info de una carrera
        carrera1.mostrarInfo();

        System.out.println();

        // 4. Crear Estudiante
        Estudiante estudiante = new Estudiante(1, "Pedro Zamora", "pedro@correo.com", "Medellín");
        System.out.println("Estudiante creado: " + estudiante);

        System.out.println();

        // 5. Estudiante busca carreras (relación 1 a *)
        estudiante.buscarCarrera();
        estudiante.suscribirse();

        System.out.println();

        // 6. Estudiante realiza TestVocacional (relación 1 a 1)
        TestVocacional test = new TestVocacional(
                1,
                "¿Te gusta la tecnología? ¿Prefieres trabajar en equipo?",
                "Ingeniería de Sistemas");
        test.realizarTest();
        System.out.println();
        test.obtenerRecomendacion();

        System.out.println("\n========================================");
        System.out.println("  Fin de la demostración SIDCU          ");
        System.out.println("========================================");

    }
}