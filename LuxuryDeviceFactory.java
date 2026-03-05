
public class LuxuryDeviceFactory extends DeviceFactory {

    @Override
    public SmartLight createLight(String id) {
        return new LuxuryLight(id);
    }

    @Override
    public SmartLock createLock(String id) {
        return new LuxuryLock(id);
    }

    @Override
    public SmartThermostat createThermostat(String id) {
        return new LuxuryThermostat(id);
    }
}
