
public class BudgetDeviceFactory extends DeviceFactory {

    @Override
    public SmartLight createLight(String id) {
        return new BudgetLight(id);
    }

    @Override
    public SmartLock createLock(String id) {
        return new BudgetLock(id);
    }

    @Override
    public SmartThermostat createThermostat(String id) {
        return new BudgetThermostat(id);
    }
}
