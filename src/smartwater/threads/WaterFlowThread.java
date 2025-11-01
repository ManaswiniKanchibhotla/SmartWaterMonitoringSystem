package smartwater.threads;

import smartwater.model.River;

public class WaterFlowThread extends Thread {
    private River river;

    public WaterFlowThread(River river) {
        this.river = river;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 3; i++) {
                river.updateData();
                river.generateReport();
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            System.err.println("Monitoring interrupted for " + river.getName());
        }
    }
}

