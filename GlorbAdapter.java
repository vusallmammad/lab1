
public class GlorbAdapter implements SmartThermostat {

    private final GlorbThermostat adaptee;

    public GlorbAdapter(GlorbThermostat adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public void setTemperature(double celsius) {
        int f = (int) Math.round(celsius * 9.0 / 5.0 + 32.0);
        adaptee.setHeatIndex(f);
        System.out.println("GlorbAdapter converted " + celsius + "C to " + f + "F and applied to legacy unit");
    }
}
