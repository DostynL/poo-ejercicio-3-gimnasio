import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Gimnasio gimnasio = new Gimnasio();
        
        boolean continuar = true;
        
        while (continuar) {
            mostrarMenu();
            int opcion = scanner.nextInt();
            scanner.nextLine();
            
            if (opcion == 1) {
                registrarMiembro(gimnasio, scanner);
            } else if (opcion == 2) {
                registrarEntrenador(gimnasio, scanner);
            } else if (opcion == 3) {
                registrarRutina(gimnasio, scanner);
            } else if (opcion == 4) {
                asignarEntrenadorAMiembro(gimnasio, scanner);
            } else if (opcion == 5) {
                asignarRutinaAMiembro(gimnasio, scanner);
            } else if (opcion == 6) {
                mostrarReportes(gimnasio);
            } else if (opcion == 7) {
                System.out.println("Gracias por usar nuestro sistema");
                continuar = false;
            } else {
                System.out.println("Opción invalida, intente nuevamente");
            }
        }
        
        scanner.close();
    }
    
    private static void mostrarMenu() {
        System.out.println("\nMENU DE OPCIONES");
        System.out.println("1. Registrar miembro");
        System.out.println("2. Registrar entrenador");
        System.out.println("3. Registrar rutina");
        System.out.println("4. Asignar entrenador a miembro");
        System.out.println("5. Asignar rutina a miembro");
        System.out.println("6. Ver reportes");
        System.out.println("7. Salir");
        System.out.print("Ingrese una opción: ");
    }
    
    private static void registrarMiembro(Gimnasio gimnasio, Scanner scanner) {
        System.out.println("\nREGISTRAR UN MIEMBRO");
        System.out.print("Ingrese el nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese el ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Ingrese el tipo de membresía: ");
        String tipoMembresia = scanner.nextLine();
        
        Miembro nuevoMiembro = new Miembro(nombre, id, tipoMembresia);
        gimnasio.agregarMiembro(nuevoMiembro);
        System.out.println("Miembro registrado con éxito.");
    }
    
    private static void registrarEntrenador(Gimnasio gimnasio, Scanner scanner) {
        System.out.println("\nREGISTRAR UN ENTRENADOR");
        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Ingrese especialidad: ");
        String especialidad = scanner.nextLine();
        
        Entrenador nuevoEntrenador = new Entrenador(nombre, id, especialidad);
        gimnasio.agregarEntrenador(nuevoEntrenador);
        System.out.println("El entrenador se ha registrado corrctamente.");
    }
    
    private static void registrarRutina(Gimnasio gimnasio, Scanner scanner) {
        System.out.println("\nREGISTRAR UNA RUTINA");
        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Ingrese una descripción de la rutina: ");
        String descripcion = scanner.nextLine();
        
        Rutina nuevaRutina = new Rutina(nombre, id, descripcion);
        gimnasio.agregarRutina(nuevaRutina);
        System.out.println("Rutina registrada correctamente.");
    }
    
    private static void asignarEntrenadorAMiembro(Gimnasio gimnasio, Scanner scanner) {
        System.out.println("\nASIGNARLE UN ENTRENADOR A UN MIEMBRO");
        System.out.print("Ingrese ID del miembro: ");
        int idMiembro = scanner.nextInt();
        System.out.print("Ingrese ID del entrenador: ");
        int idEntrenador = scanner.nextInt();
        
        gimnasio.asignarEntrenadorMiembro(idMiembro, idEntrenador);
        System.out.println("Asignación completada.");
    }
    
    private static void asignarRutinaAMiembro(Gimnasio gimnasio, Scanner scanner) {
        System.out.println("\nASIGNARLE RUTINA A UN MIEMBRO:");
        System.out.print("Ingrese ID del miembro: ");
        int idMiembro = scanner.nextInt();
        System.out.print("Ingrese ID de la rutina: ");
        int idRutina = scanner.nextInt();
        
        gimnasio.asignarRutinaMiembro(idMiembro, idRutina);
        System.out.println("Asignación terminada.");
    }
    
    private static void mostrarReportes(Gimnasio gimnasio) {
        System.out.println("\nREPORTES:");
        System.out.println("Rutina con más practicantes: " + gimnasio.getRutinaConMasPracticantes());
        System.out.println("Total de rutinas activas: " + gimnasio.getTotalRutinasActivas());
        System.out.println("Entrenador con más alumnos: " + gimnasio.getEntrenadorConMasAlumnos());
    }
}