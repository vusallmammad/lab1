
public class Main {

    public static void main(String[] args) {
        CloudConnection a = CloudConnection.getInstance();
        CloudConnection b = CloudConnection.getInstance();
        System.out.println("instanceA=" + Integer.toHexString(System.identityHashCode(a)));
        System.out.println("instanceB=" + Integer.toHexString(System.identityHashCode(b)));
        System.out.println("same=" + (a == b));
        a.connect("https://cloud.omnihub.example", "api-key-123");
        DeviceFactory factory = new BudgetDeviceFactory();
        SmartLight bl = factory.createLight("bud-1");
        SmartLock bk = factory.createLock("bud-1");
        SmartThermostat bt = factory.createThermostat("bud-1");
        bl.turnOn();
        bk.lock();
        bt.setTemperature(19.5);
        factory = new LuxuryDeviceFactory();
        SmartLight ll = factory.createLight("lux-1");
        SmartLock lk = factory.createLock("lux-1");
        SmartThermostat lt = factory.createThermostat("lux-1");
        ll.turnOn();
        lk.lock();
        lt.setTemperature(22.0);
        GlorbThermostat legacy = new GlorbThermostat();
        SmartThermostat adapter = new GlorbAdapter(legacy);
        adapter.setTemperature(25.0);
        System.out.println(legacy.legacyReport());
    }
}
