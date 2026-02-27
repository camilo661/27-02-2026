package factory;

import productos.PlanMovil;

public interface PlanFactory {
    PlanMovil crearPlanBasico();
    PlanMovil crearPlanPremium();
}