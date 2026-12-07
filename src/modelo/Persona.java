package modelo;

/**
 * Clase padre (abstracta) de Propietario y Cliente.
 * Agrupa los atributos comunes: codigo, nombre, direccion y telefono.
 * HERENCIA: Propietario y Cliente heredan de Persona.
 * POLIMORFISMO: cada hija implementa getTipo() y sobrescribe mostrarDatos().
 */
public abstract class Persona {

    protected int codigo;
    protected String nombre;
    protected String direccion;
    protected String telefono;

    public Persona() {
    }

    public Persona(int codigo, String nombre, String direccion, String telefono) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    /** Metodo abstracto: cada clase hija dice que tipo de persona es. */
    public abstract String getTipo();

    /** Metodo que las hijas sobrescriben (polimorfismo). */
    public String mostrarDatos() {
        return getTipo() + "\nCodigo: " + codigo
                + "\nNombre: " + nombre
                + "\nDireccion: " + direccion
                + "\nTelefono: " + telefono;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }
}
