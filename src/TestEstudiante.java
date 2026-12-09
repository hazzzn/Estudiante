public class TestEstudiante {
    public static void main(String[] args) {
        // 1. Crear tres estudiantes válidos (probando los límites 0 y 10)
        Estudiante e1 = new Estudiante("Carlos Ruiz", 20, 0.0);
        Estudiante e2 = new Estudiante("Elena Pérez", 22, 10.0);
        Estudiante e3 = new Estudiante("Miguel Sanz", 19, 7.5);

        e1.mostrarInformacion();
        e2.mostrarInformacion();
        e3.mostrarInformacion();

        // 2. Probar nota inválida (10.5) sobre un estudiante existente
        try {
            e3.setNota(10.5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al modificar nota (10.5): " + e.getMessage());
        }

        // 3. Intentar crear un estudiante con nota -1 (no debe incrementar el contador)
        try {
            Estudiante eInvalido = new Estudiante("Lucía Gil", 21, -1.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear estudiante con nota -1: " + e.getMessage());
        }

        // 4. Mostrar el total de estudiantes válidos creados (debe ser 3)
        System.out.println("Total de estudiantes válidos creados: " + Estudiante.getTotalEstudiantes());
    }
}
