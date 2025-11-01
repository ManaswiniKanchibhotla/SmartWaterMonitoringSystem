package smartwater.sensors;

import smartwater.interfaces.Monitorable;

public class Sensor implements Monitorable {
    private String sensorId;
    private double waterLevel;
    private double pollutionIndex;
    private double flowRate;

    public Sensor(String sensorId) {
        this.sensorId = sensorId;
    }

    @Override
    public void readData() {
        // Simulate random readings
        waterLevel = 10 + Math.random() * 90;
        pollutionIndex = Math.random() * 10;
        flowRate = 50 + Math.random() * 100;
    }

    @Override
    public void triggerAlert() {
        if (waterLevel > 80)
            System.out.println("ALERT: High water level detected! Flood risk!");
        else if (pollutionIndex > 7)
            System.out.println("ALERT: High pollution detected!");
    }

    public double getWaterLevel() { return waterLevel; }
    public double getPollutionIndex() { return pollutionIndex; }
    public double getFlowRate() { return flowRate; }
}
