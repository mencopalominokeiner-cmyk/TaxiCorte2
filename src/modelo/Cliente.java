package modelo;

/**
 * Cliente hereda de Persona (codigo, nombre, direccion, telefono)
 * y agrega: servicios, abreviatura, estrato, cantidad, tipoPlan y valorPlan.
 */
public class Cliente extends Persona {

    private double servicios;
    private String abreviatura;
    private int estrato;
    private int cantidad;
    private String tipoPlan;
    private double valorPlan;

    public Cliente() {
        super();
    }

    public Cliente(int codigo, String nombre, String direccion, String telefono,
            double servicios, String abreviatura, int estrato, int cantidad,
            String tipoPlan, double valorPlan) {
        super(codigo, nombre, direccion, telefono);
        this.servicios = servicios;
        this.abreviatura = abreviatura;
        this.estrato = estrato;
        this.cantidad = cantidad;
        this.tipoPlan = tipoPlan;
        this.valorPlan = valorPlan;
    }

    @Override
    public String getTipo() {
        return "CLIENTE";
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos()
                + "\nServicios: " + servicios
                + "\nAbreviatura: " + abreviatura
                + "\nEstrato: " + estrato
                + "\nCantidad: " + cantidad
                + "\nTipo plan: " + tipoPlan
                + "\nValor plan: " + valorPlan;
    }

    public double getServicios() {
        return servicios;
    }

    public void setServicios(double servicios) {
        this.servicios = servicios;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public int getEstrato() {
        return estrato;
    }

    public void setEstrato(int estrato) {
        this.estrato = estrato;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getTipoPlan() {
        return tipoPlan;
    }

    public void setTipoPlan(String tipoPlan) {
        this.tipoPlan = tipoPlan;
    }

    public double getValorPlan() {
        return valorPlan;
    }

    public void setValorPlan(double valorPlan) {
        this.valorPlan = valorPlan;
    }
}
