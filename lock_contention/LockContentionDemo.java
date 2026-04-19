public class LockContentionDemo {

    private static final Object LOCK = new Object();

    public static void main(String[] args) throws Exception {
        for (int i = 1; i <= 8; i++) {
            Thread t = new Thread(() -> doWork(), "worker-" + i);
            t.start();
        }

        Thread.sleep(Long.MAX_VALUE);
    }

    private static void doWork() {
        synchronized (LOCK) {
            System.out.println(Thread.currentThread().getName() + " acquired LOCK");
            slowOperation();
            System.out.println(Thread.currentThread().getName() + " finished slow operation");
        }
    }

    private static void slowOperation() {
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}