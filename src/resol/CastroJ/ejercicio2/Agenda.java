package resol.CastroJ.ejercicio2;

import java.util.ArrayList;

public class Agenda {

    private ArrayList<Contacto> contactos;
    private int capacidadMaxima;

    // Crea una agenda vacía con la capacidad indicada por el usuario.
    public Agenda(int capacidadMaxima) {
        this.contactos = new ArrayList<>();
        this.capacidadMaxima = capacidadMaxima;
    }

    //Crea una agenda vacía con capacidad máxima de 10 contactos.
    public Agenda() {
        this.contactos = new ArrayList<>();
        this.capacidadMaxima = 10;
    }

    // Agrega un nuevo contacto a la agenda verificando antes, que haya espacio disponible y que el teléfono no exista.
    public void agregarContacto(Contacto c) {
        if (agendaLlena()) {
            System.out.println("La agenda está llena, no se pueden agregar más contactos.");
            return;
        }
        if (existeContacto(c)) {
            System.out.println("Ya existe un contacto con el teléfono: " + c.getTelefono());
            return;
        }
        contactos.add(c);
        System.out.println("Contacto agregado: " + c.getNombre());
    }

    // Verifica si ya existe un contacto con el mismo teléfono.
    public boolean existeContacto(Contacto c) {
        // Recorremos la lista y comparamos teléfonos manualmente
        for (Contacto contacto : contactos) {
            if (contacto.getTelefono().equals(c.getTelefono())) {
                return true; // Encontró un teléfono igual, existe
            }
        }
        return false; // No encontró ninguno igual, no existe
    }

    // Muestra todos los contactos almacenados en la agenda.
    public void listarContactos() {
        System.out.println("\nAgenda (" + contactos.size() + "/" + capacidadMaxima + " contactos):");

        //con isEmpty verificamso si esta vacia o no la lista 
        if (contactos.isEmpty()) {
            System.out.println("La agenda está vacía.");
        } else {
            for (int i = 0; i < contactos.size(); i++) {
                System.out.println("[" + (i + 1) + "] " + contactos.get(i));
            }
        }
    }

    // Busca un contacto por nombre y muestra sus datos.
    public void buscaContacto(String nombre) {
        boolean encontrado = false;

        for (Contacto c : contactos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Contacto encontrado: " + c.getNombre() + " - " + c.getTelefono());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontró ningún contacto con el nombre: " + nombre);
        }
    }

    // Elimina un contacto de la agenda.
    public void eliminarContacto(Contacto c) {
        boolean eliminado = contactos.remove(c);

        if (eliminado) {
            System.out.println("Contacto eliminado correctamente.");
        } else {
            System.out.println("No se encontró el contacto con teléfono: " + c.getTelefono());
        }
    }

    // Verifica si la cantidad de contactos alcanzó el límite máximo.
    public boolean agendaLlena() {
        return contactos.size() >= capacidadMaxima;
    }

    // Calcula cuántos lugares quedan disponibles en la agenda.
    public int espacioLibre() {
        return capacidadMaxima - contactos.size();
    }

}

