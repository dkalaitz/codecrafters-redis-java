import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class StoreHandler {

    private final Map<String, String> store;

    public StoreHandler() {
        store = new ConcurrentHashMap<>();
    }

    public String get(String key) {
        if (store.containsKey(key)) {
            return store.get(key);
        }

        return null;
    }

    public void set(String key, String value) {
        store.put(key, value);
    }
}
