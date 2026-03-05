
public class GlorbThermostat {

    private int heatIndexF;

    public GlorbThermostat() {
    }

    public void setHeatIndex(int fahrenheit) {
        this.heatIndexF = fahrenheit;
    }

    public int getHeatIndex() {
        return heatIndexF;
    }

    public String legacyReport() {
        return "GlorbLegacy heatIndex=" + heatIndexF + "F";
    }
}
