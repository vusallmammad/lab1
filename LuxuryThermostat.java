
public class LuxuryThermostat implements SmartThermostat {

    private final String id;
    private double temperature;

    public LuxuryThermostat(String id) {
        this.id = id;
    }

    @Override
    public void setTemperature(double celsius) {
        this.temperature = celsius;
        System.out.println("LuxuryThermostat " + id + " optimizing to " + celsius + "C using AI");
    }
}
