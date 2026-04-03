import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Persona> personas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nSistema de Gestion de Cursos en Linea");
            System.out.println("1. Registrar Estudiante");
            System.out.println("2. Registrar Instructor");
            System.out.println("3. Consultar Persona por ID");
            System.out.println("4. Mostrar Todas las Personas");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            int opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    registrarEstudiante(personas, scanner);
                    break;
                case 2:
                    registrarInstructor(personas, scanner);
                    break;
                case 3:
                    consultarPersona(personas, scanner);
                    break;
                case 4:
                    mostrarTodas(personas);
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    return;
                default:
                    System.out.println("Opcion invalida.");
            }
        }
    }

    private static void registrarEstudiante(ArrayList<Persona> personas, Scanner scanner) {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();
        if (nombre.isEmpty()) {
            System.out.println("Nombre no puede estar vacio.");
            return;
        }
        System.out.print("Identificacion: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("Identificacion no puede estar vacia.");
            return;
        }
        if (idExiste(personas, id)) {
            System.out.println("Identificacion ya existe.");
            return;
        }
        System.out.print("Correo: ");
        String correo = scanner.nextLine().trim();
        if (correo.isEmpty()) {
            System.out.println("Correo no puede estar vacio.");
            return;
        }
        System.out.print("Curso Inscrito: ");
        String curso = scanner.nextLine().trim();
        if (curso.isEmpty()) {
            System.out.println("Curso no puede estar vacio.");
            return;
        }
        personas.add(new Estudiante(nombre, id, correo, curso));
        System.out.println("Estudiante registrado exitosamente.");
    }

    private static void registrarInstructor(ArrayList<Persona> personas, Scanner scanner) {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();
        if (nombre.isEmpty()) {
            System.out.println("Nombre no puede estar vacio.");
            return;
        }
        System.out.print("Identificacion: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("Identificacion no puede estar vacia.");
            return;
        }
        if (idExiste(personas, id)) {
            System.out.println("Identificacion ya existe.");
            return;
        }
        System.out.print("Correo: ");
        String correo = scanner.nextLine().trim();
        if (correo.isEmpty()) {
            System.out.println("Correo no puede estar vacio.");
            return;
        }
        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine().trim();
        if (especialidad.isEmpty()) {
            System.out.println("Especialidad no puede estar vacia.");
            return;
        }
        personas.add(new Instructor(nombre, id, correo, especialidad));
        System.out.println("Instructor registrado exitosamente.");
    }

    private static void consultarPersona(ArrayList<Persona> personas, Scanner scanner) {
        System.out.print("Ingrese la identificacion: ");
        String id = scanner.nextLine().trim();
        for (Persona p : personas) {
            if (p.getIdentificacion().equals(id)) {
                p.mostrarInformacion();
                return;
            }
        }
        System.out.println("Persona no encontrada.");
    }

    private static void mostrarTodas(ArrayList<Persona> personas) {
        if (personas.isEmpty()) {
            System.out.println("No hay personas registradas.");
            return;
        }
        for (Persona p : personas) {
            p.mostrarInformacion();
        }
    }

    private static boolean idExiste(ArrayList<Persona> personas, String id) {
        for (Persona p : personas) {
            if (p.getIdentificacion().equals(id)) {
                return true;
            }
        }
        return false;
    }
}