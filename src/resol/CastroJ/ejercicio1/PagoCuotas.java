package resol.CastroJ.ejercicio1;

//recibo precio base, si hay cupon o no y la cantida de cuotas --> devulvo precio final
public class PagoCuotas implements MetodoPago {

    //creamos otro atributo privado, donde van la cantidad de cuotas 
    private int cuotas;

    //constructor --> guarda la cantidad de coutas 
    // new PagoCoutas(6); --> sig q el usuario eligio 6 cuotas 
    public PagoCuotas(int cuotas) {
        this.cuotas = cuotas;
    }

    //accedemos a ver cuantas cuotas elegio el cliente 
    public int getCuotas() {
        return cuotas;
    }

    @Override
    public double calcularPrecioFinal(double precioBase, boolean cupon) {
        double precio = precioBase;

        //preguntamos si hay cupon, esto devuelve true o false 
        if (cupon) {
            precio = precio - precio * 0.10;
        }

        //se le aplica el recargo en base a la cantidad de cuotas 
        // 12 coutas --> 12%
        // 6 coutas --> 8%
        // 3 coutas --> 5%
        if (cuotas > 12) {
            precio = precio + precio * 0.12;
        } else if (cuotas > 6) {
            precio = precio + precio * 0.08;
        } else if (cuotas > 3) {
            precio = precio + precio * 0.05;
        }

        //retorna el precio
        return precio;
    }

    //cumple con el constrato y le devuelve la descripcion del tipo de pago --> pago en cuotas 
    @Override
    public String getDescripcion() {
        return "Pago en cuotas";
    }
}