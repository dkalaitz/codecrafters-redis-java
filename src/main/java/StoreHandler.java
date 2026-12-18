import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class StoreHandler {

    private final Map<String, RedisEntry> store;

    public StoreHandler() {
        store = new ConcurrentHashMap<>();
    }

    public String get(String key) {
        if (store.containsKey(key) && !keyExpired(key)) {
            return store.get(key).getValue();
        }

        return null;
    }

    public void set(String key, String value, Long expiryTime) {
        Long expiryTimeMillis = null;
        if (expiryTime != null) {
            expiryTimeMillis = System.currentTimeMillis() + expiryTime;
        }
        store.put(key, new RedisEntry(value, expiryTimeMillis));
    }

    private boolean keyExpired(String key) {
        return store.get(key).getExpiryTime() != null && store.get(key).getExpiryTime() <= System.currentTimeMillis();
    }
}
