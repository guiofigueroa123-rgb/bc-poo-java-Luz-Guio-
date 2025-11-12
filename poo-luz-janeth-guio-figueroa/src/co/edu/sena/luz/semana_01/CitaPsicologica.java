public class CitaPsicologica {
    // === ATRIBUTOS

    // 1. String
    private String codigoCita;
    // 2. String
    private String psicologoAsignado;
    // 3. String
    private String pacienteID;
    // 4. int (usado para la duración)
    private int duracionMinutos;
    // 5. boolean
    private boolean completada;

    // Costo base por minuto para cálculo
    private static final double COSTO_BASE_POR_MINUTO = 1500.0; // $1,500 COP

    // === CONSTRUCTOR ===
    public CitaPsicologica(String codigoCita, String psicologoAsignado, String pacienteID, int duracionMinutos) {
        this.codigoCita = codigoCita;
        this.psicologoAsignado = psicologoAsignado;
        this.pacienteID = pacienteID;
        this.duracionMinutos = duracionMinutos;
        // La cita siempre inicia como NO completada
        this.completada = false;
    }

    // === MÉTODOS

    // 1. Método void (Imprime información)
    /**
     * Muestra toda la información clave de la cita en la consola.
     */
    public void mostrarDetalleCita() {
        System.out.println("\n--- Detalle de Cita Psicológica ---");
        System.out.println("Código de Cita: " + this.codigoCita);
        System.out.println("Psicólogo Asignado: " + this.psicologoAsignado);
        System.out.println("ID Paciente: " + this.pacienteID);
        System.out.println("Duración Estimada: " + this.duracionMinutos + " minutos");

        // Uso del boolean para mostrar el estado
        String estado = this.completada ? "**SESIÓN FINALIZADA**" : "Pendiente de realizar";
        System.out.println("Estado de la Cita: " + estado);
    }

    // 2. Método que retorna un valor calculado (Retorna double)
    /**
     * Calcula el costo total de la sesión basado en la duración en minutos.
     * @return Costo total en pesos colombianos (double).
     */
    public double calcularCostoTotal() {
        // Multiplica la duración por el costo base por minuto
        double costoTotal = this.duracionMinutos * COSTO_BASE_POR_MINUTO;
        return costoTotal;
    }

    // 3. Método Getter
    /**
     * Retorna el nombre del psicólogo asignado a esta cita.
     * @return Nombre del psicólogo (String).
     */
    public String getPsicologoAsignado() {
        return this.psicologoAsignado;
    }

    // 4. Método Setter
    /**
     * Permite cambiar el estado de la cita a completada o pendiente.
     * @param completada El nuevo estado (true si se terminó, false si está pendiente).
     */
    public void setCompletada(boolean completada) {
        this.completada = completada;
    }
}