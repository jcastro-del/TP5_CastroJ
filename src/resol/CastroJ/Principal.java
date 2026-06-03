package resol.CastroJ;
import java.util.Scanner;

import resol.CastroJ.ejercicio1.Ejercicio1;
import resol.CastroJ.ejercicio2.Ejercicio2;

public class Principal {
  public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("==== SELECCIONE UNA OPCION ====");
        System.out.println("(0) - Finalizar");
        System.out.println("(1) - Tienda de Ropa ");
        System.out.println("(2) - Agenda Telefonica");

        int opcion = teclado.nextInt();

        switch (opcion) {
            case 1:
                Ejercicio1.ejecutar();
                break;
            case 2:
                Ejercicio2.ejecutar();
            case 0:
                System.out.println("El sistema finalizo!");
                break;
            default:
                System.out.println("Opcion invalida!");
        }

        teclado.close();
    }
}
