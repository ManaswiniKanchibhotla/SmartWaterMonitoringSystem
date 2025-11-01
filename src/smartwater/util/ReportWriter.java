package smartwater.util;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;
import smartwater.model.River;

public class ReportWriter {
    public static void saveReport(River river) {
        try (FileWriter fw = new FileWriter(river.getName() + "_Report.txt", true)) {
            fw.write("Report for " + river.getName() + " (" + new Date() + ")\n");
            fw.write("Water Level: " + river.getWaterLevel() + "\n");
            fw.write("Flow Rate: " + river.getFlowRate() + "\n");
            fw.write("Pollution Index: " + river.getPollutionIndex() + "\n\n");
        } catch (IOException e) {
            System.err.println("Error writing report: " + e.getMessage());
        }
    }
}
