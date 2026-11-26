package software.creational.singleton.task2;
public class SoftwareLab1 {
    private final PrintSpooler spooler = PrintSpooler.getInstance();

    public PrintSpooler getSpooler() {
        return spooler;
    }

    public void submitJobs() {
        spooler.addPrintJob("SoftwareLab1", "OOP_Assignment.pdf");
        spooler.addPrintJob("SoftwareLab1", "SCD_Lab9_Report.pdf");
    }
}