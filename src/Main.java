import Usuarios.Estudiante;
import Usuarios.Profesor;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Biblioteca biblio = new Biblioteca(10, 10, 20);

        biblio.agregarLibro(new Libro("111", "Java Básico", "sebas",30,20));
        biblio.agregarLibro(new Libro("222", "Estructuras de Datos", "isis",20,5));
        biblio.agregarLibro(new Libro("333", "Bases de Datos", "juanse",12,3));

        biblio.registrarUsuario(new Estudiante("1","pablo","pablo@123",4));
        biblio.registrarUsuario(new Estudiante("E2", "Luis","luisq123",6));
        biblio.registrarUsuario(new Profesor("P1", "Dr. Pérez","profe@123","ingenieria"));

        try {
            String id1 = biblio.prestar("E1", "222", 5);
            System.out.println("Préstamo válido: " + id1);

            biblio.prestar("E1", "111", 20); // días inválidos

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            biblio.prestar("E2", "222", 5); // copia no disponible
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            biblio.prestar("X1", "111", 5); // usuario inexistente
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            biblio.devolver("PR-1");
            biblio.devolver("PR-1"); // devolver 2 veces
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        biblio.listarLibrosDisponibles();
        biblio.listarPrestamosActivos();
    }
}
