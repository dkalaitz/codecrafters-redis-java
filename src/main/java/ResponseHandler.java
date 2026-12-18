import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ResponseHandler {

    private static final String PING_RESPONSE = "+PONG\r\n";

    public static byte[] getResponse(byte[] request, StoreHandler storeHandler) {
        List<String> arguments = parseRequest(request);
        String command = arguments.getFirst().toLowerCase(Locale.ROOT);
        return switch (command) {
            case "ping" -> PING_RESPONSE.getBytes();
            case "echo" -> encodeBulkString(arguments.get(1));
            case "get" -> getCommand(storeHandler, arguments.get(1));
            case "set" -> setCommand(storeHandler, arguments.subList(1, arguments.size()));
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

    private static byte[] getCommand(StoreHandler storeHandler, String key) {
        String value = storeHandler.get(key);

        if (value == null)
            return "$-1\r\n".getBytes();

        return encodeBulkString(value);
    }

    private static byte[] setCommand(StoreHandler storeHandler, List<String> arguments) {

        Long expiryTime = null;

        if (arguments.size() > 2 && arguments.get(2).equalsIgnoreCase("px")) {
            expiryTime = Long.parseLong(arguments.get(3));
        }

        storeHandler.set(arguments.getFirst(), arguments.get(1), expiryTime);
        return "+OK\r\n".getBytes();
    }

}
