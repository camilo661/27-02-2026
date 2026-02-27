package productos;

public class MovistarPremium implements PlanMovil {
    public String getNombre() { return "Movistar Premium"; }
    public double getPrecio() { return 42.00; }
    public int getDatosGB() { return 30; }
    public String getOperador() { return "Movistar"; }
}