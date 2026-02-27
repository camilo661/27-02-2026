package factory;

import productos.ClaroBasico;
import productos.ClaroPremium;
import productos.PlanMovil;

public class ClaroFactory implements PlanFactory {
    public PlanMovil crearPlanBasico() {
        return new ClaroBasico();
    }
    public PlanMovil crearPlanPremium() {
        return new ClaroPremium();
    }
}