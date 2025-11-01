package smartwater.main;

import java.util.ArrayList;
import smartwater.model.*;
import smartwater.sensors.Sensor;
import smartwater.threads.WaterFlowThread;
import smartwater.util.ReportWriter;

public class SmartWaterMonitoringSystem {
    public static void main(String[] args) {
        System.out.println("=== Smart Water Conservation & River Monitoring System ===");

        Sensor sensor1 = new Sensor("S001");
        Sensor sensor2 = new Sensor("S002");

        River ganga = new UrbanRiver("Ganga", "Varanasi", sensor1, 1.5);
        River yamuna = new RuralRiver("Yamuna", "Agra", sensor2, 5.0);

        ganga.addPollutant("Plastic");
        ganga.addPollutant("Industrial Waste");
        yamuna.addPollutant("Fertilizer");

        ArrayList<River> rivers = new ArrayList<>();
        rivers.add(ganga);
        rivers.add(yamuna);

        for (River r : rivers) {
            new WaterFlowThread(r).start();
        }

        try { Thread.sleep(7000); } catch (InterruptedException e) { e.printStackTrace(); }

        for (River r : rivers) {
            ReportWriter.saveReport(r);
            System.out.println("✅ Report saved for " + r.getName());
        }

        System.out.println("\nMonitoring Completed Successfully.");
    }
}

