package productos;

public class TigoPremium implements PlanMovil {
    public String getNombre() { return "Tigo Premium"; }
    public double getPrecio() { return 38.00; }
    public int getDatosGB() { return 20; }
    public String getOperador() { return "Tigo"; }
}