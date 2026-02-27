package factory;

import productos.MovistarBasico;
import productos.MovistarPremium;
import productos.PlanMovil;

public class MovistarFactory implements PlanFactory {
    public PlanMovil crearPlanBasico() {
        return new MovistarBasico();
    }
    public PlanMovil crearPlanPremium() {
        return new MovistarPremium();
    }
}