public class Estudiante {
    private static int totalEstudiantes = 0;

    private String nombre;
    private int edad;
    private double nota;

    public Estudiante(String nombre, int edad, double nota) {
        setNombre(nombre);
        setEdad(edad);
        setNota(nota);
        totalEstudiantes++; // Solo incrementa si pasa todas las validaciones anteriores
    }

    public static int getTotalEstudiantes() {
        return totalEstudiantes;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo ni estar vacío.");
        }
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 10 (ambos incluidos).");
        }
        this.nota = nota;
    }

    public void mostrarInformacion() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "Estudiante: " + nombre + " | Edad: " + edad + " años | Nota: " + nota;
    }
}
