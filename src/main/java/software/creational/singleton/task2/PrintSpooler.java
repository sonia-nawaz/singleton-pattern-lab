package software.creational.singleton.task2;

import java.util.LinkedList;
import java.util.Queue;

public class PrintSpooler {

    private static PrintSpooler instance;
    private final Queue<String> jobQueue = new LinkedList<>();

    private PrintSpooler() {
        System.out.println("[Spooler] PrintSpooler created once.");
    }

    public static PrintSpooler getInstance() {
        if (instance == null) {
            instance = new PrintSpooler();
        }
        return instance;
    }

    public void addPrintJob(String labName, String documentName) {
        jobQueue.add(labName + " -> " + documentName);
        System.out.println("[" + labName + "] Added job: " + documentName);
    }

    public void processNextJob() {
        String job = jobQueue.poll();
        if (job == null) {
            System.out.println("[Spooler] No pending jobs.");
        } else {
            System.out.println("[Spooler] Printing: " + job);
        }
    }

    public int getPendingJobCount() {
        return jobQueue.size();
    }
}