import java.util.*;

public class AsistenciaApp {
    private List<Alumno> alumnos = new ArrayList<>();

    public void agregarAlumno(String nombre, String apellido,Integer edad){
        alumnos.add(new Alumno(nombre,apellido, edad));
    }

    public void pasarAsistencia(){
        Scanner sc = new Scanner(System.in);
        for(Alumno alumno : alumnos){
            System.out.println("Esta presente " + alumno.getNombre() + " " + alumno.getApellido() + "? (s/n)");
            String respuesta = sr.nextLine();
            if (respuesta.equalsIgnoreCase("n")) {
                alumno.agregarFalta();
            }
    }
    
}
    public void mostrarFaltas() {
        for (Alumno a : alumnos) {
            System.out.println(a.getNombre() + ": " + a.getFaltas() + " faltas");
        }
    }


}
