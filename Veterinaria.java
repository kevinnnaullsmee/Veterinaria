import java.util.ArrayList;
import java.util.Scanner;

public class Veterinaria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Mascota> mascotas = new ArrayList<>();
        ArrayList<Cita> citas = new ArrayList<>();
        int opcion;

        do {
            System.out.println("\n--- MENÚ VETERINARIA ---");
            System.out.println("1  Registrar mascota");
            System.out.println("2  Agendar cita");
            System.out.println("3  Citas programadas");
            System.out.println("4  Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre de la mascota: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese tipo de animal (perro, gato, etc.): ");
                    String tipo = sc.nextLine();
                    System.out.print("Ingrese edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine(); 
                    mascotas.add(new Mascota(nombre, tipo, edad));
                    System.out.println("Mascota registrada con éxito.");
                    break;

                case 2:
                    if (mascotas.isEmpty()) {
                        System.out.println("Primero registre al menos una mascota.");
                        break;
                    }
                    System.out.println("Seleccione la mascota:");
                    for (int i = 0; i < mascotas.size(); i++) {
                        Mascota m = mascotas.get(i);
                        System.out.println((i + 1) + ". " + m.nombre + " (" + m.tipoAnimal + ")");
                    }
                    int indice = sc.nextInt();
                    sc.nextLine();
                    if (indice < 1 || indice > mascotas.size()) {
                        System.out.println("Opción inválida.");
                        break;
                    }
                    Mascota mascotaSeleccionada = mascotas.get(indice - 1);

                    System.out.print("Ingrese fecha (dd-mm-aaaa): ");
                    String fecha = sc.nextLine();
                    System.out.print("Ingrese hora: ");
                    String hora = sc.nextLine();
                    System.out.print("Ingrese motivo: ");
                    String motivo = sc.nextLine();

                    citas.add(new Cita(fecha, hora, motivo, mascotaSeleccionada));
                    System.out.println("Cita registrada con éxito.");
                    break;

                case 3:
                    if (citas.isEmpty()) {
                        System.out.println("No hay citas registradas.");
                    } else {
                        System.out.println("\n--- CITAS AGENDADAS: ---");
                        for (Cita c : citas) {
                            System.out.println("Cita para " + c.mascota.nombre + " (" + c.mascota.tipoAnimal + 
                                               ") el " + c.fecha + " a las " + c.hora + " por " + c.motivo + ".");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 4);

        sc.close();
    }
}
