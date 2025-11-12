public class Main {
      public static void main(String[] args) {
        System.out.println("=========================================================");
        System.out.println("=== PROGRAMA DE DEMOSTRACIÓN - MENTE SANA PSICOLOGÍA ===");
        System.out.println("=========================================================\n");

        // 1. CREAR MÍNIMO 2 OBJETOS DE LA CLASE PSICOLOGO
        System.out.println("--- 👥 INSTANCIACIÓN DE PSICÓLOGOS ---\n");

        Psicologo draMarti = new Psicologo(
                "TP-890123",
                "Dra. Alejandra Martínez",
                "Clínica",
                7 // Años de experiencia
        );

        Psicologo drGomez = new Psicologo(
                "TP-954321",
                "Dr. Ricardo Gómez",
                "Organizacional",
                3 // Años de experiencia
        );

        // 2. CREAR MÍNIMO 2 OBJETOS DE LA CLASE CITAPSICOLOGICA
        System.out.println("--- 🗓️ INSTANCIACIÓN DE CITAS ---\n");

        CitaPsicologica cita1 = new CitaPsicologica(
                "CITA-042",
                draMarti.getNombreCompleto(), // Usa el nombre del psicólogo 1
                "P-10934",
                60
        );

        CitaPsicologica cita2 = new CitaPsicologica(
                "CITA-043",
                drGomez.getNombreCompleto(), // Usa el nombre del psicólogo 2
                "P-11005",
                90 // Una sesión más larga
        );


        // 3. LLAMAR A TODOS LOS MÉTODOS IMPLEMENTADOS

        // A. PRUEBA DE MÉTODOS DE PSICOLOGO (4 métodos: mostrar, esSenior, emitirDiagnostico, getNombre, setAñosExp)
        System.out.println("\n--- 🧑‍⚕️ PRUEBA DE FUNCIONALIDAD DEL PSICÓLOGO ---\n");

        // Psicólogo 1: Dra. Martínez
        draMarti.mostrarFichaProfesional(); // Método 1: void mostrarFichaProfesional()
        System.out.println("Es Senior (>5 años exp.): " + draMarti.esPsicologoSenior()); // Método 2: boolean esPsicologoSenior()
        System.out.println("Nombre (Getter): " + draMarti.getNombreCompleto()); // Método 3: Getter
        System.out.println("Acción: " + draMarti.emitirDiagnosticoPreliminar()); // Método 4: String emitirDiagnosticoPreliminar()

        System.out.println("--- Dr. Gómez cumple un año más ---");
        // Psicólogo 2: Dr. Gómez (uso del Setter)
        drGomez.setAñosExperiencia(drGomez.añosExperiencia + 1); // Método 5: Setter (usando atributo público o un getter+setter)
        drGomez.mostrarFichaProfesional();
        System.out.println("Es Senior (>5 años exp.): " + drGomez.esPsicologoSenior());


        // B. PRUEBA DE MÉTODOS DE CITAPSICOLOGICA (4 métodos: mostrar, calcularCosto, getPsicologo, setCompletada)
        System.out.println("\n--- 📝 PRUEBA DE FUNCIONALIDAD DE LA CITA ---\n");

        // Cita 1: Pendiente
        cita1.mostrarDetalleCita(); // Método 1: void mostrarDetalleCita()
        double costo1 = cita1.calcularCostoTotal(); // Método 2: double calcularCostoTotal()
        System.out.println("Costo Estimado: $" + (int)costo1 + " COP");
        System.out.println("Verificación (Getter): Psicólogo asignado es " + cita1.getPsicologoAsignado()); // Método 3: Getter

        System.out.println("\n--- Cita 2: Sesión Finalizada ---");
        // Cita 2: Finalizada (uso del Setter)
        cita2.setCompletada(true); // Método 4: Setter
        cita2.mostrarDetalleCita();
        double costo2 = cita2.calcularCostoTotal();
        System.out.println("Costo Final: $" + (int)costo2 + " COP");

        System.out.println("\n=========================================================");
        System.out.println("=== FIN DEL PROGRAMA DE DEMOSTRACIÓN ===");
        System.out.println("=========================================================");
    }
}