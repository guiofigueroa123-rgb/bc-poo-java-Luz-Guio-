Análisis Orientado a Objetos - Centro de Psicología "Mente Sana"
1. Identificación del Dominio
   Nombre del negocio: Mente Sana Tipo: Centro de Psicología / Atención en Salud Mental Descripción: Mente Sana es un centro de atención psicológica ubicado en Bogotá, Usaquén. Ofrece terapias individuales y familiares, evaluaciones vocacionales, y cuenta con psicólogos especializados para atender a niños, adolescentes y adultos, gestionando aproximadamente 150 consultas semanales.

2. Objetos Identificados
   Objeto Principal: CitaPsicologica
   ¿Qué es?: Es la unidad fundamental de servicio en el centro; representa una sesión programada y ejecutada entre un paciente y un psicólogo.

Atributos identificados:

codigoCita: String - Identificador único de la cita para seguimiento y facturación.

psicologoAsignado: String - Nombre del profesional que realiza la sesión (establece la relación).

pacienteID: String - Identificador único del paciente que asiste a la sesión.

duracionMinutos: int - Tiempo estimado o real de la sesión (usado para cálculo de costos).

completada: boolean - Indica si la sesión ya se llevó a cabo (true) o está pendiente (false).

Métodos identificados:

mostrarDetalleCita(): Imprime en consola todos los detalles de la cita (código, psicólogo, paciente, estado).

calcularCostoTotal(): Retorna un valor (double) calculado en base a duracionMinutos y una tarifa por minuto.

getPsicologoAsignado(): Retorna el nombre del profesional asignado (método getter).

setCompletada(boolean): Permite actualizar el estado de la cita, marcándola como finalizada (método setter).

Objeto Secundario: Psicologo
¿Qué es?: Es el profesional de la salud mental que labora en el centro, cuya función es atender las citas programadas.

Atributos identificados:

tarjetaProfesional: String - Identificador único y legal para ejercer la profesión.

nombreCompleto: String - Nombre e identificación del profesional.

especialidad: String - Área de enfoque (Clínica, Educativa, Organizacional).

añosExperiencia: int - Número de años que lleva ejerciendo la profesión.

Métodos identificados:

mostrarFichaProfesional(): Imprime los datos clave del profesional.

esPsicologoSenior(): Retorna true si la experiencia supera un umbral (ej. 5 años), false en caso contrario.

emitirDiagnosticoPreliminar(): Simula la acción central del psicólogo al finalizar la sesión.

setAñosExperiencia(int): Permite actualizar el atributo añosExperiencia.

3. Relación entre Objetos
   Tipo de relación: Asociación Simple (relación de "usa un").

Descripción: La clase CitaPsicologica usa el nombre de un objeto Psicologo para asignarse a una sesión. Conceptual y lógicamente, la CitaPsicologica no puede existir sin un Psicologo que la atienda. En el diseño actual, la relación se implementa a través del atributo psicologoAsignado: String dentro de la cita, que vincula la información de ambas entidades.

4. Justificación del Diseño
   ¿Por qué elegí estos objetos? Elegí CitaPsicologica y Psicologo porque son los dos actores principales que interactúan para generar el valor central del negocio (la consulta). Modelarlos como clases permite encapsular sus datos y sus responsabilidades de forma independiente y clara.

¿Por qué estos atributos son importantes?

CitaPsicologica: Los atributos como codigoCita y completada son cruciales para la gestión administrativa (saber qué cobrar y qué está pendiente). duracionMinutos es vital para el cálculo de ingresos del centro.

Psicologo: tarjetaProfesional y especialidad son esenciales para la validez legal y la correcta asignación de citas según el tipo de terapia requerida.

¿Por qué estos métodos son necesarios?

calcularCostoTotal(): Es la lógica de negocio fundamental para generar ingresos.

setCompletada(): Refleja la transición de estado más importante de una cita: de agendada a realizada.

esPsicologoSenior(): Permite implementar lógica de tarifas o asignación de casos complejos en el futuro, diferenciando a los profesionales.

5. Comparación: POO vs Programación Estructurada
   Sin POO (Estructurado): Para gestionar 150 citas, usaríamos variables sueltas y arreglos paralelos. Por ejemplo, un arreglo codigosCita[], otro psicologos[], otro duraciones[]. La lógica para calcular el costo requeriría una función global que tome todos los datos necesarios como parámetros: calcularCosto(codigoCita, duracionMinutos, costoBase). Esto haría el código repetitivo, difícil de mantener y muy propenso a errores al manejar grandes volúmenes de datos.

Con POO: La información y el comportamiento (métodos) de una CitaPsicologica se encapsulan en un solo objeto. Para calcular el costo de la cita1, simplemente llamas cita1.calcularCostoTotal(). Si la Dra. Martínez es un objeto Psicologo, todos sus datos están contenidos dentro de esa instancia. Esto hace el código más modular, escalable y fácil de leer porque modela directamente las entidades del mundo real.

Ventajas específicas en mi dominio:

Auditoría y Trazabilidad: Cada objeto CitaPsicologica es una unidad atómica que puede ser rastreada (quién, cuándo, cuánto, estado), simplificando la auditoría semanal de las 150 consultas.

Mantenimiento (Psicólogos): Si un psicólogo cambia de especialidad, solo se actualiza el objeto Psicologo mediante un setter, sin afectar la estructura de las citas ya creadas, facilitando la gestión del personal.

Encapsulamiento: Protege datos sensibles (como la tarjetaProfesional o los identificadores internos) al hacerlos private y solo permitir la modificación a través de métodos controlados, mejorando la seguridad del sistema.

6. Diagrama de Clases (Opcional)
   ┌──────────────────────────┐      ┌───────────────────────────┐
   │ CitaPsicologica          │──────>│ Psicologo                 │
   ├──────────────────────────┤      ├───────────────────────────┤
   │ - codigoCita: String     │      │ - tarjetaProfesional: Str │
   │ - psicologoAsignado: Str │      │ - nombreCompleto: String  │
   │ - pacienteID: String     │      │ - especialidad: String    │
   │ - duracionMinutos: int   │      │ - añosExperiencia: int    │
   │ - completada: boolean    │      ├───────────────────────────┤
   ├──────────────────────────┤      │ + mostrarFichaProfesional()│
   │ + mostrarDetalleCita()   │      │ + esPsicologoSenior(): bool│
   │ + calcularCostoTotal(): dbl│    │ + emitirDiagnostico()    │
   │ + getPsicologoAsignado(): Str│  │ + setAñosExperiencia(int)│
   │ + setCompletada(boolean) │      └───────────────────────────┘
   └──────────────────────────┘