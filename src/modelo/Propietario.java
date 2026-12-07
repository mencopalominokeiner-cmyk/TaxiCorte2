package modelo;

/**
 * Propietario hereda de Persona (codigo, nombre, direccion, telefono)
 * y agrega: cedula, sexo, peso, estatura y estado.
 */
public class Propietario extends Persona {

    private String cedula;
    private String sexo;
    private double peso;
    private double estatura;
    private String estado;

    public Propietario() {
        super();
    }

    public Propietario(int codigo, String cedula, String nombre, String direccion,
            String telefono, String sexo, double peso, double estatura, String estado) {
        super(codigo, nombre, direccion, telefono);
        this.cedula = cedula;
        this.sexo = sexo;
        this.peso = peso;
        this.estatura = estatura;
        this.estado = estado;
    }

    @Override
    public String getTipo() {
        return "PROPIETARIO";
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos()
                + "\nCedula: " + cedula
                + "\nSexo: " + sexo
                + "\nPeso: " + peso
                + "\nEstatura: " + estatura
                + "\nEstado: " + estado;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getEstatura() {
        return estatura;
    }

    public void setEstatura(double estatura) {
        this.estatura = estatura;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
