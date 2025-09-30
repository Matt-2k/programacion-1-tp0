public class App {
    public static void main(String[] args) {
        Carrera ing = new Carrera("Ingeniería");

        Estudiante juan = new Estudiante("Juan");
        juan.agregarMateria(new Materia("Matemáticas", "MAT101", 4, 8));
        juan.agregarMateria(new Materia("Programación", "PRG101", 6, 9));

        Estudiante ana = new Estudiante("Ana");
        ana.agregarMateria(new Materia("Matemáticas", "MAT101", 4, 10));
        ana.agregarMateria(new Materia("Física", "FIS101", 5, 7));

        ing.agregarEstudiante(juan);
        ing.agregarEstudiante(ana);

        ing.listarEstudiantes();
    }
}
