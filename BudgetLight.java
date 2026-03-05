
public class BudgetLight implements SmartLight {

    private final String id;

    public BudgetLight(String id) {
        this.id = id;
    }

    @Override
    public void turnOn() {
        System.out.println("BudgetLight " + id + " playing basic glow");
    }
}
