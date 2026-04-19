import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class HighAllocationRateDemo {

    public static void main(String[] args) throws Exception {
        long iteration = 0;

        while (true) {
            processBatch();

            if (iteration % 100 == 0) {
                System.out.println("Completed batches: " + iteration);
            }

            iteration++;
        }
    }

    private static void processBatch() {
        List<RequestData> batch = new ArrayList<>(10_000);

        for (int i = 0; i < 10_000; i++) {
            String id = UUID.randomUUID().toString();
            String payloadText = "payload-" + id + "-" + i;
            byte[] payloadBytes = payloadText.repeat(10).getBytes();

            RequestData data = new RequestData(id, payloadText, payloadBytes);
            batch.add(data);
        }

        long total = 0;
        for (RequestData data : batch) {
            total += data.payloadBytes.length;
            total += data.id.length();
            total += data.payloadText.length();
        }

        if (total == -1) {
            System.out.println("Impossible");
        }
    }

    private static final class RequestData {
        private final String id;
        private final String payloadText;
        private final byte[] payloadBytes;

        private RequestData(String id, String payloadText, byte[] payloadBytes) {
            this.id = id;
            this.payloadText = payloadText;
            this.payloadBytes = payloadBytes;
        }
    }
}