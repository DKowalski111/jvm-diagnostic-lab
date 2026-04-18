public class DeadlockDemo {

    private static final Object LOCK_A = new Object();
    private static final Object LOCK_B = new Object();

    public static void main(String[] args) throws Exception {
        Thread t1 = new Thread(() -> {
            synchronized (LOCK_A) {
                System.out.println(Thread.currentThread().getName() + " acquired LOCK_A");
                sleep(1000);
                synchronized (LOCK_B) {
                    System.out.println(Thread.currentThread().getName() + " acquired LOCK_B");
                }
            }
        }, "deadlock-thread-1");

        Thread t2 = new Thread(() -> {
            synchronized (LOCK_B) {
                System.out.println(Thread.currentThread().getName() + " acquired LOCK_B");
                sleep(1000);
                synchronized (LOCK_A) {
                    System.out.println(Thread.currentThread().getName() + " acquired LOCK_A");
                }
            }
        }, "deadlock-thread-2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}