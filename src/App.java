import java.util.ArrayList;
import java.util.List;

class alumno {
    int id;
    String nombre;
    double calificacion;

    alumno(int id, String nombre, double calificacion) {
        this.id = id;
        this.nombre = nombre;
        this.calificacion = calificacion;
    }
}

public class App {
    public static void main(String[] args) {

        List<alumno> lista = new ArrayList<>();
        lista.add(new alumno(1, "ana", 85));
        lista.add(new alumno(2, "luis", 70));
        lista.add(new alumno(3, "pedro", 55));
        lista.add(new alumno(4, "marta", 90));
        lista.add(new alumno(5, "sofia", 100));
        lista.add(new alumno(6, "carlos", 40));

        System.out.println("lista de alumnos:");
        for (alumno a : lista) {
            System.out.println("id: " + a.id + " nombre: " + a.nombre + " calificacion: " + a.calificacion);
        }

        double suma = 0;
        for (alumno a : lista) {
            suma = suma + a.calificacion;
        }
        double promedio = suma / 6; 
        System.out.println("promedio: " + promedio);

        List<alumno> listaNueva = new ArrayList<>();
        for (alumno a : lista) {
            if (a.calificacion >= 60) {
                listaNueva.add(a);
            }
        }
        lista = listaNueva;

        System.out.println("-------------------------");
        System.out.println("lista despues de eliminar reprobados:");
        for (alumno a : lista) {
            System.out.println("id: " + a.id + " nombre: " + a.nombre + " calificacion: " + a.calificacion);
        }
    }
}