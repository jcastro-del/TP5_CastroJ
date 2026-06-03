package resol.CastroJ.ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

    public static void ejecutar() {
        Scanner teclado = new Scanner(System.in);

        // Creamos la agenda con tamaño por defecto (10 contactos)
        Agenda agenda = new Agenda();

        int opcion;

        do {
            System.out.println("\n=== AGENDA TELEFÓNICA ===");
            System.out.println("[1] Agregar contacto");
            System.out.println("[2] Listar contactos");
            System.out.println("[3] Buscar contacto por nombre");
            System.out.println("[4] Eliminar contacto");
            System.out.println("[5] Verificar si existe un contacto");
            System.out.println("[6] Ver si la agenda está llena");
            System.out.println("[7] Ver espacio libre");
            System.out.println("[0] Volver al menú principal");
            System.out.print("Elegí una opción: ");

            opcion = teclado.nextInt();
            teclado.nextLine(); // Limpia el buffer del scanner

            switch (opcion) {

                case 1:
                    // Pedimos los datos y creamos un nuevo Contacto
                    System.out.print("Nombre: "); 
                    String nombre = teclado.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = teclado.nextLine();
                    agenda.agregarContacto(new Contacto(nombre, telefono));
                    break;

                case 2:
                    agenda.listarContactos();
                    break;

                case 3:
                    System.out.print("Nombre a buscar: ");
                    String nombreBusqueda = teclado.nextLine();
                    agenda.buscaContacto(nombreBusqueda);
                    break;

                case 4:
                    // Para eliminar solo necesitamos el teléfono, porque equals() compara por teléfono
                    System.out.print("Teléfono del contacto a eliminar: ");
                    String telefonoEliminar = teclado.nextLine();
                    agenda.eliminarContacto(new Contacto("", telefonoEliminar));
                    break;

                case 5:
                    System.out.print("Teléfono a verificar: ");
                    String telefonoVerificar = teclado.nextLine();
                    boolean existe = agenda.existeContacto(new Contacto("", telefonoVerificar));
                    if (existe) {
                        System.out.println("El contacto existe en la agenda.");
                    } else {
                        System.out.println("El contacto NO existe en la agenda.");
                    }
                    break;

                case 6:
                    if (agenda.agendaLlena()) {
                        System.out.println("La agenda está llena.");
                    } else {
                        System.out.println("La agenda tiene espacio disponible.");
                    }
                    break;

                case 7:
                    System.out.println("Espacio libre: " + agenda.espacioLibre() + " contacto/s.");
                    break;

                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;

                default:
                    System.out.println("Opción no válida, intentá de nuevo.");
            }

        } while (opcion != 0); 
    }
}
