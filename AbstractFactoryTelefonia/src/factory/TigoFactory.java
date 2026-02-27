package factory;

import productos.PlanMovil;
import productos.TigoBasico;
import productos.TigoPremium;

public class TigoFactory implements PlanFactory {
    public PlanMovil crearPlanBasico() {
        return new TigoBasico();
    }
    public PlanMovil crearPlanPremium() {
        return new TigoPremium();
    }
}