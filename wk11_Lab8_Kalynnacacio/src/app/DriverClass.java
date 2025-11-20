package app;

public class DriverClass {

    public static void main(String[] args) {

        System.out.println("Creating threads...");

        InventoryMgmt obj = new InventoryMgmt();

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                obj.addStock("P001", 5);
            }
        }, "Thread-Add");

        Thread t2 = new Thread(new Runnable() {
            public void run() {
                obj.removeStock("P001", 2);
            }
        }, "Thread-Remove1");

        Thread t3 = new Thread(new Runnable() {
            public void run() {
                obj.removeStock("P001", 1);
            }
        }, "Thread-Remove2");

        System.out.println("Starting threads...");
        t1.start();
        t2.start();
        t3.start();
    }
}
