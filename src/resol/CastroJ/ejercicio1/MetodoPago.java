package resol.CastroJ.ejercicio1;

//interface 
public interface MetodoPago {
    double calcularPrecioFinal(double precioBase, boolean cupon);
    String getDescripcion();
}