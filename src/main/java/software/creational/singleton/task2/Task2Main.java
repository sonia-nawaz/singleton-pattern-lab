package software.creational.singleton.task2;
public class Task2Main {

    public static void main(String[] args) {
        SoftwareLab1 lab1 = new SoftwareLab1();
        NetworkingLab2 lab2 = new NetworkingLab2();

        // both labs must hold the same spooler
        System.out.println("Same spooler (lab1 == lab2): "
                + (lab1.getSpooler() == lab2.getSpooler()));
        System.out.println("Lab1 HashCode: " + System.identityHashCode(lab1.getSpooler()));
        System.out.println("Lab2 HashCode: " + System.identityHashCode(lab2.getSpooler()));

        // 2 jobs from lab1, 1 from lab2
        lab1.submitJobs();
        lab2.submitJobs();

        PrintSpooler spooler = PrintSpooler.getInstance();
        System.out.println("Pending jobs: " + spooler.getPendingJobCount());

        // process everything in FIFO order
        while (spooler.getPendingJobCount() > 0) {
            spooler.processNextJob();
        }
        System.out.println("Pending jobs after processing: " + spooler.getPendingJobCount());
    }
}