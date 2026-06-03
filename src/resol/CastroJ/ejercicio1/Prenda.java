package resol.CastroJ.ejercicio1;

public class Prenda {

    //atributos privados, solo podemos acceder a ellos con set o get
    private String tipo;
    private double precioBase;
    private String talle;


    //este es nuestro constructor, sirve para crear una prenda 
    //new prenda("camisa", 15000, "M")
    public Prenda(String tipo, double precioBase, String talle) {
        this.tipo = tipo;
        this.precioBase = precioBase;
        this.talle = talle;
    }

    //estos get nos sirve leer esos datos desde otas clases 
    public String getTipo() {
        return tipo;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public String getTalle() {
        return talle;
    }

    //sirve para mostrar de forma linda cuando hacemos ese print
    @Override
    public String toString() {
        return tipo + " | Talle: " + talle + " | Precio: $" + precioBase;
    }
}