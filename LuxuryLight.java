
public class LuxuryLight implements SmartLight {

    private final String id;

    public LuxuryLight(String id) {
        this.id = id;
    }

    @Override
    public void turnOn() {
        System.out.println("LuxuryLight " + id + " illuminating with adaptive color and glass finish");
    }
}
