package smartwater.model;

import smartwater.sensors.Sensor;

public class RuralRiver extends River {
    private double irrigationUsage;

    public RuralRiver(String name, String location, Sensor sensor, double irrigationUsage) {
        super(name, location, sensor);
        this.irrigationUsage = irrigationUsage;
    }

    @Override
    public void generateReport() {
        waterLevel -= irrigationUsage;
        displayInfo();
        System.out.println("Adjusted Water Level (after Irrigation): " + waterLevel);

        if (waterLevel < 20)
            System.out.println("⚠️ ALERT: Low water level in " + name + "!");
    }
}
