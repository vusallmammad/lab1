
public class LuxuryLock implements SmartLock {

    private final String id;

    public LuxuryLock(String id) {
        this.id = id;
    }

    @Override
    public void lock() {
        System.out.println("LuxuryLock " + id + " locked (Face ID enabled)");
    }
}
