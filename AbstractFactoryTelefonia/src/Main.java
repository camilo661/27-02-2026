import factory.ClaroFactory;
import factory.MovistarFactory;
import factory.PlanFactory;
import factory.TigoFactory;
import productos.PlanMovil;

public class Main {
    public static void main(String[] args) {
        System.out.println("📱 COMPARATIVA DE PLANES TELEFONICOS");
        System.out.println("=====================================\n");

        PlanFactory operador = new ClaroFactory();

        PlanMovil basico = operador.crearPlanBasico();
        PlanMovil premium = operador.crearPlanPremium();

        System.out.println("Planes del operador seleccionado:");
        mostrarPlan(basico);
        mostrarPlan(premium);

        System.out.println("\n📊 COMPARATIVA DE TODOS LOS OPERADORES:");
        compararTodos();
    }

    static void mostrarPlan(PlanMovil plan) {
        System.out.printf("🏢 %-18s | 💰 $%6.2f | 📊 %2dGB%n",
                plan.getNombre(), plan.getPrecio(), plan.getDatosGB());
    }

    static void compararTodos() {
        PlanFactory[] operadores = {
                new ClaroFactory(),
                new MovistarFactory(),
                new TigoFactory()
        };

        System.out.println("\n--- PLANES BASICOS ---");
        for (PlanFactory op : operadores) {
            PlanMovil plan = op.crearPlanBasico();
            System.out.printf("%-10s: $%6.2f (%dGB)%n",
                    plan.getOperador(), plan.getPrecio(), plan.getDatosGB());
        }

        System.out.println("\n--- PLANES PREMIUM ---");
        for (PlanFactory op : operadores) {
            PlanMovil plan = op.crearPlanPremium();
            System.out.printf("%-10s: $%6.2f (%dGB)%n",
                    plan.getOperador(), plan.getPrecio(), plan.getDatosGB());
        }
    }
}