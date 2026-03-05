
public class BudgetLock implements SmartLock {

    private final String id;

    public BudgetLock(String id) {
        this.id = id;
    }

    @Override
    public void lock() {
        System.out.println("BudgetLock " + id + " locked (no camera)");
    }
}
