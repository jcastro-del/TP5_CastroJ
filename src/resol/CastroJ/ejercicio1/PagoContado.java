package resol.CastroJ.ejercicio1;

//recibo: precio base y si hay cupon o no --> devuelvo precio final
//PagoContado es un metodo de pago 
//esta obligado a tener q calcular el precio final y dar una descripcion
public class PagoContado implements MetodoPago {

    //usamos override por q estamos sobreescribiendo un metodo 
    @Override
    public double calcularPrecioFinal(double precioBase, boolean cupon) {
        
        //copia el precio base de una variable llamada precio
        double precio = precioBase;

        //se le aplica el descuento del 15%
        precio = precio - precio * 0.15;

        //se pregunta si tiene cupon
        if (cupon) {
            precio = precio - precio * 0.10;
        }

        //retorna el precio 
        return precio;
    }

    //cumple con el constrato y le devuelve la descripcion del tipo de pago --> pago contado
    @Override
    public String getDescripcion() {
        return "Pago al contado";
    }
}