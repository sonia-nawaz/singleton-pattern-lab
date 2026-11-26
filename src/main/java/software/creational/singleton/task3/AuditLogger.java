package software.creational.singleton.task3;

public class AuditLogger {

    // volatile stops threads from seeing a half-built object
    private static volatile AuditLogger instance;

    private AuditLogger() {
        System.out.println("[Logger] AuditLogger constructor called by "
                + Thread.currentThread().getName());
    }

    public static AuditLogger getInstance() {
        if (instance == null) {                    // 1st check (no lock, fast)
            synchronized (AuditLogger.class) {
                if (instance == null) {            // 2nd check (inside lock)
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    instance = new AuditLogger();
                }
            }
        }
        return instance;
    }
}