package smartwater.model;

import java.util.HashSet;
import smartwater.sensors.Sensor;

public abstract class River {
    protected String name;
    protected String location;
    protected double waterLevel;
    protected double pollutionIndex;
    protected double flowRate;
    protected Sensor sensor;
    protected HashSet<String> pollutants = new HashSet<>();

    public River(String name, String location, Sensor sensor) {
        this.name = name;
        this.location = location;
        this.sensor = sensor;
    }

    public void updateData() {
        try {
            sensor.readData();
            this.waterLevel = sensor.getWaterLevel();
            this.pollutionIndex = sensor.getPollutionIndex();
            this.flowRate = sensor.getFlowRate();
        } catch (Exception e) {
            System.err.println("Error updating data for " + name + ": " + e.getMessage());
        }
    }

    public void displayInfo() {
        System.out.println("\nRiver: " + name + " (" + location + ")");
        System.out.println("Water Level: " + waterLevel + " cm");
        System.out.println("Flow Rate: " + flowRate + " m³/s");
        System.out.println("Pollution Index: " + pollutionIndex);
    }

    public void addPollutant(String pollutant) {
        pollutants.add(pollutant);
    }

    public abstract void generateReport();

    public String getName() { return name; }
    public double getWaterLevel() {
        return waterLevel;
    }

    public double getFlowRate() {
        return flowRate;
    }

    public double getPollutionIndex() {
        return pollutionIndex;
    }

}
