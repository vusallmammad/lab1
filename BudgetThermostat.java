
public class BudgetThermostat implements SmartThermostat {

    private final String id;
    private double temperature;

    public BudgetThermostat(String id) {
        this.id = id;
    }

    @Override
    public void setTemperature(double celsius) {
        this.temperature = celsius;
        System.out.println("BudgetThermostat " + id + " set to " + celsius + "C (basic, slower response)");
    }
}
