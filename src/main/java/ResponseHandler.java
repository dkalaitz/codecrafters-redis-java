import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class ResponseHandler {

    private static final String PING_RESPONSE = "+PONG\r\n";

    public static byte[] getResponse(byte[] request) {
        String[] arguments = parseRequest(request);
        String command = arguments[0].toLowerCase(Locale.ROOT);
        return switch (command) {
            case "ping" -> PING_RESPONSE.getBytes();
            case "echo" -> {
                if (arguments[1] != null) {
                    yield arguments[1].getBytes();
                } else {
                    yield "".getBytes();
                }
            }
            default -> throw new IllegalStateException("Unexpected value: " + command);
        };
    }

    private static String[] parseRequest(byte[] request) {
        String requestString = new String(request);

        return requestString.split("\r\n");
    }
}
