package resol.CastroJ.ejercicio1;
import java.util.ArrayList;
import java.util.Scanner;


public class Ejercicio1 {
    public static void ejecutar() {
        //llamamos al Scanner
        Scanner teclado = new Scanner(System.in);

        //creamos una lista para guardar muchas prendas (lista vacia)
        ArrayList<Prenda> catalogo = new ArrayList<>();
        
        //array para guardar compras
        ArrayList<Compra> compras = new ArrayList<>();

        //esto carga esa lista de prendas 
        catalogo.add(new Prenda("Camisa", 15000, "M"));
        catalogo.add(new Prenda("Pantalon", 25000, "L"));
        catalogo.add(new Prenda("Zapatillas", 60000, "42"));
        catalogo.add(new Prenda("Campera", 80000, "XL"));

        int opcion;

        do {
            System.out.println("\n=== TIENDA DE ROPA ===");
            System.out.println("1. Ver catalogo y comprar");
            System.out.println("2. Listar compras realizadas");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\n=== CATALOGO ===");

                    //este for recorre la lista y va mostrando cada prenda
                    //catalogo.size() --> devuelve la cantidad total de los elementos q tiene la lista en ese momento
                    // catalogo.get() --> obtiene el elemento guardado en la posicion i de la lista 
                    for (int i = 0; i < catalogo.size(); i++) {
                        System.out.println((i + 1) + ". " + catalogo.get(i));
                    }

                    //pedimos al usuario q seleccione la prenda y la almacenamos en seleccion
                    System.out.print("Seleccione una prenda: ");
                    int seleccion = teclado.nextInt();


                    //el usuario eligio un num menor a uno? o el usuario ingreso un numero mayor a cuatro?
                    if (seleccion < 1 || seleccion > catalogo.size()) {
                        System.out.println("Prenda invalida.");
                        break;
                    }

                    // Obtengo del catálogo la prenda que eligió el usuario.
                    // pero el ArrayList empieza en la posición 0 
                    // Resto 1 porque el usuario ve las opciones desde 1,
                    Prenda prendaElegida = catalogo.get(seleccion - 1);

                    //damos a elegir y guardamos el num con el metodo de pago
                    System.out.println("\nMetodo de pago:");
                    System.out.println("1. Pago al contado");
                    System.out.println("2. Pago en cuotas");
                    System.out.print("Opcion: ");
                    int opcionPago = teclado.nextInt();

                    //variable q almacena el metodo de pago elegido por el usuario 
                    MetodoPago metodoPago;

                    //segun la opcion elegida se crea el objeto de pago correspondiente 
                    if (opcionPago == 1) {
                        
                        //se crea un pago contado
                        metodoPago = new PagoContado();

                    } else if (opcionPago == 2) {

                        //solicitamos la cantidad de coutas
                        System.out.print("Cantidad de cuotas: ");
                        int cuotas = teclado.nextInt();

                        //se crea un pago en cuotas con la cantidad ingresada
                        metodoPago = new PagoCuotas(cuotas);
                        
                    } else {
                        System.out.println("Metodo de pago invalido.");
                        break;
                    }

                    //preguntamos si tiene o no cupon
                    System.out.print("Tiene cupon valido? 1 = Si / 2 = No: ");
                    int opcionCupon = teclado.nextInt();

                    boolean tieneCupon;

                    //si opcion = 1 devuelve true, tiene cupon si no devuelve false
                    if(opcionCupon == 1){
                        tieneCupon = true;
                    } else {
                        tieneCupon = false;
                    }

                    //constructor q crea la compra 
                    Compra compra = new Compra(prendaElegida, metodoPago, tieneCupon);
                    compras.add(compra);

                    //nos muesta el detalle 
                    compra.mostrarDetalle();
                    break;

                case 2:

                    //isEmpty nos devuelve true o false 
                    if (compras.isEmpty()) {

                        System.out.println("No hay compras realizadas.");

                    } else {

                        //recorremos todas las compras guardadas en el array
                        for (Compra c : compras) {
                            
                            //moestrramos el detalle de cada compra
                            c.mostrarDetalle();

                        }

                    }
                    break;

                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);
    }
}