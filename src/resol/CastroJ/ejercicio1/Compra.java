package resol.CastroJ.ejercicio1;

//ejercicio 1 pregunta y organiza
//PagoCoutas o PagoContado calculan 
//compra guarda y muestra 
//esta clase representa la compra completa
public class Compra {

    //lo q necesita guardar de la compra
    private Prenda prenda;  // que compro?
    private MetodoPago metodoPago;  //como pago?
    private boolean cupon;  //uso cupon?
    private double precioFinal; //cuanto termino pagando?

    //nuestro constructor de la compra 
    public Compra(Prenda prenda, MetodoPago metodoPago, boolean cupon) {
        this.prenda = prenda;
        this.metodoPago = metodoPago;
        this.cupon = cupon;
        //Calcula el total de la compra enviando el precio de la prenda y el cupón al método de pago elegido (Contado o Cuotas)
        this.precioFinal = metodoPago.calcularPrecioFinal(prenda.getPrecioBase(), cupon);
    }

    //esto nos imprime los datos de la compra 
    public void mostrarDetalle() {
        System.out.println("\n=== DETALLE DE COMPRA ===");
        System.out.println("Prenda: " + prenda.getTipo());
        System.out.println("Talle: " + prenda.getTalle());
        System.out.println("Precio base: $" + prenda.getPrecioBase());
        System.out.println("Metodo de pago: " + metodoPago.getDescripcion());

        // el metodo de pago usado es un  PagoContado? nos devuelve true / false 
        if (metodoPago instanceof PagoContado) {

            //si fue un pago contado, muestra el descuento por contado
            System.out.println("Descuento por contado: 15%");
        
        }

        //el metodo de pago usado es un PagoCoutas? --> si lo fue entra, sino sigue de largo
        if (metodoPago instanceof PagoCuotas) {

            PagoCuotas pago = (PagoCuotas) metodoPago;
            System.out.println("Cantidad de cuotas: " + pago.getCuotas());

            if (pago.getCuotas() > 12) {
                System.out.println("Recargo por cuotas: 12%");
            } else if (pago.getCuotas() > 6) {
                System.out.println("Recargo por cuotas: 8%");
            } else if (pago.getCuotas() > 3) {
                System.out.println("Recargo por cuotas: 5%");
            } else {
                System.out.println("Recargo por cuotas: 0%");
            }
        }

        //si tiene cupn aplica descuento sino descuento no aplicado
        if (cupon) {
            System.out.println("Descuento por cupon: 10%");
        } else {
            System.out.println("Descuento por cupon: No aplicado");
        }

        System.out.println("Precio final: $" + precioFinal);
    }
}