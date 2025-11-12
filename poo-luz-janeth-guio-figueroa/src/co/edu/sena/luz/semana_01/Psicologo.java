public class Psicologo {
    // === ATRIBUTOS

    public String tarjetaProfesional; // Identificador único y legal
    public String nombreCompleto;
    public String especialidad; // (ej: Clínica, Educativa, Organizacional)
    public int añosExperiencia;

    // === CONSTRUCTOR ===
    public Psicologo(String tarjetaProfesional, String nombreCompleto, String especialidad, int añosExperiencia) {
        this.tarjetaProfesional = tarjetaProfesional;
        this.nombreCompleto = nombreCompleto;
        this.especialidad = especialidad;
        this.añosExperiencia = añosExperiencia;
    }

    // === MÉTODOS

    // 1. Método void para imprimir información
    /**
     * Muestra la ficha profesional básica del psicólogo.
     */
    public void mostrarFichaProfesional() {
        System.out.println("\n--- Ficha Profesional ---");
        System.out.println("Nombre: " + this.nombreCompleto);
        System.out.println("T.P.: " + this.tarjetaProfesional);
        System.out.println("Especialidad: " + this.especialidad);
        System.out.println("Experiencia: " + this.añosExperiencia + " años");
    }

    // 2. Método que verifica una condición (Retorna boolean)
    /**
     * Verifica si el psicólogo está calificado como senior (más de 5 años de experiencia).
     * @return true si es senior, false en caso contrario.
     */
    public boolean esPsicologoSenior() {
        return this.añosExperiencia >= 5;
    }

    // 3. Método que realiza una acción relacionada al dominio (Retorna String)
    /**
     * Simula la acción de emitir un diagnóstico preliminar.
     * @return Mensaje con el tipo de diagnóstico basado en la especialidad.
     */
    public String emitirDiagnosticoPreliminar() {
        return "El psicólogo " + this.nombreCompleto + " emite una impresión diagnóstica basada en su especialidad en " + this.especialidad + ".";
    }

    // Getter para obtener el nombre (útil para la relación con la cita)
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    // Setter de experiencia (si el psicólogo cumple un nuevo año)
    public void setAñosExperiencia(int añosExperiencia) {
        this.añosExperiencia = añosExperiencia;
    }
}