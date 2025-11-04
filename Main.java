public class Main {
        public static void main(String[] args) {
        AsistenciaApp app = new AsistenciaApp();
        app.agregarAlumno("Armando", "Torres", 35);
        app.agregarAlumno("Israel");
        app.agregarAlumno("Emanuel");

        app.pasarAsistencia();
        app.mostrarFaltas();
        app.verificarFaltas();    
    }
}
