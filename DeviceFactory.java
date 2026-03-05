
public abstract class DeviceFactory {

    public abstract SmartLight createLight(String id);

    public abstract SmartLock createLock(String id);

    public abstract SmartThermostat createThermostat(String id);
}
