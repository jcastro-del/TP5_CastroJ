package resol.CastroJ.ejercicio2;

//creamos nuestra clase de molde  --> representa una persona
public class Contacto {

    //creamos los atributos privados 
    private String nombre;
    private String telefono;
    
    //creamos el constructor 
    public Contacto (String nombre, String telefono){
        this.nombre = nombre;
        this.telefono = telefono;
    }

    //accedemos a la info de los atributos privado con get
    public String getNombre() {
        return nombre;
    }

    public String getTelefono(){
        return telefono;
    }

    //mostramos la info
    @Override
    public String toString(){
        return "Nombre: " + nombre + 
            " / Telefono: " + telefono;
    }
}
