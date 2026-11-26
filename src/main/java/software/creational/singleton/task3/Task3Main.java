package software.creational.singleton.task3;

public class Task3Main {

    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[5];

        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(() -> {
                AuditLogger logger = AuditLogger.getInstance();
                System.out.println(Thread.currentThread().getName()
                        + " HashCode: " + System.identityHashCode(logger));
            }, "Thread-" + (i + 1));
        }

        for (Thread t : threads) {
            t.start();
        }
        for (Thread t : threads) {
            t.join(); // wait so output finishes before the program ends
        }
    }
}