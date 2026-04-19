import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureStarvationDemo {

    private static final ExecutorService EXECUTOR = Executors.newFixedThreadPool(2);

    public static void main(String[] args) throws Exception {
        for (int i = 1; i <= 8; i++) {
            Thread t = new Thread(() -> handleRequest(), "request-" + i);
            t.start();
        }

        Thread.sleep(Long.MAX_VALUE);
    }

    private static void handleRequest() {
        try {
            Future<String> future = EXECUTOR.submit(() -> slowTask());
            String result = future.get();
            System.out.println(Thread.currentThread().getName() + " got result: " + result);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static String slowTask() {
        try {
            Thread.sleep(30000);
            return "done by " + Thread.currentThread().getName();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "interrupted";
        }
    }
}