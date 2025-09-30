import java.util.ArrayList;

public class Estudiante {
    private String nombre;
    private ArrayList<Materia> materias = new ArrayList<>();

    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    public void agregarMateria(Materia materia) {
        materias.add(materia);
    }

    public double calcularPromedio() {
        if (materias.isEmpty()) return 0;
        double suma = 0;
        for (Materia m : materias) {
            suma += m.getCalificacion();
        }
        return suma / materias.size();
    }

    public String getNombre() { return nombre; }
}
