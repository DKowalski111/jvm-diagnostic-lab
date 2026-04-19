import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MemoryLeakDemo {

    private static final Map<String, SessionContext> SESSIONS = new HashMap<>();

    public static void main(String[] args) throws Exception {
        int i = 0;

        while (true) {
            String sessionId = UUID.randomUUID().toString();
            SessionContext ctx = new SessionContext(sessionId, "user-" + i);

            SESSIONS.put(sessionId, ctx);

            if (i % 1000 == 0) {
                System.out.println("Created sessions: " + i);
            }

            i++;
            Thread.sleep(10);
        }
    }

    static class SessionContext {
        private final String sessionId;
        private final String user;
        private final byte[] payload = new byte[1024];

        SessionContext(String sessionId, String user) {
            this.sessionId = sessionId;
            this.user = user;
        }
    }
}