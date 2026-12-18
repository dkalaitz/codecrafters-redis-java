import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ResponseHandler {

    private static final String PING_RESPONSE = "+PONG\r\n";

    public static byte[] getResponse(byte[] request) {
        List<String> arguments = parseRequest(request);
        String command = arguments.getFirst().toLowerCase(Locale.ROOT);
        return switch (command) {
            case "ping" -> PING_RESPONSE.getBytes();
            case "echo" -> encodeBulkString(arguments.get(1));
            default -> throw new IllegalStateException("Unexpected value: " + command);
        };
    }

    private static List<String> parseRequest(byte[] request) {
        String requestString = new String(request);

        String[] parts = requestString.split("\r\n");
        List<String> arguments = new ArrayList<>();

        for (int i = 2; i < parts.length; i=i+2) {
            arguments.add(parts[i]);
        }

        return arguments;
    }

    private static byte[] encodeBulkString(String value) {
        byte[] bytes = value.getBytes();

        String response = "$" + bytes.length + "\r\n" + value + "\r\n";

        return response.getBytes();
    }

}
