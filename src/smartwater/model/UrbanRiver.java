package smartwater.model;

import smartwater.sensors.Sensor;

public class UrbanRiver extends River {
    private double industrialWasteFactor;

    public UrbanRiver(String name, String location, Sensor sensor, double industrialWasteFactor) {
        super(name, location, sensor);
        this.industrialWasteFactor = industrialWasteFactor;
    }

    @Override
    public void generateReport() {
        pollutionIndex += industrialWasteFactor;
        displayInfo();
        System.out.println("Adjusted Pollution Index (with Industrial Waste): " + pollutionIndex);

        if (pollutionIndex > 7)
            System.out.println("⚠️ ALERT: Severe pollution in " + name + "!");
    }
}
