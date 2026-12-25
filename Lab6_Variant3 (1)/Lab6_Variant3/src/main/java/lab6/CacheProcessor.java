package lab6;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Reads cache areas and provides a small map-based cache demonstration.
 */
public class CacheProcessor {
    /**
     * Returns cache area names from a class annotation.
     * @param type class to inspect
     * @return array of cache area names
     */
    public String[] getCacheAreas(Class<?> type) {
        if (type == null) {
            throw new IllegalArgumentException("Класс не должен быть null");
        }
        Cache annotation = type.getAnnotation(Cache.class);
        return annotation == null ? new String[0] : annotation.value();
    }

    /**
     * Prints all cache areas or a message when there are none.
     * @param type class to inspect
     */
    public void printCacheAreas(Class<?> type) {
        String[] areas = getCacheAreas(type);
        if (areas.length == 0) {
            System.out.println("Список кешируемых областей пуст");
        } else {
            System.out.println("Кешируемые области: " + String.join(", ", areas));
        }
    }

    /**
     * Stores a value only when the class declares the requested cache area.
     * @param type annotated class
     * @param area cache area name
     * @param key value key
     * @param value value to store
     * @param storage simple storage used to imitate a cache
     * @return true when value was stored
     */
    public boolean putIfEnabled(Class<?> type, String area, String key, Object value,
                                Map<String, Object> storage) {
        if (area == null || key == null || storage == null) {
            throw new IllegalArgumentException("Аргументы кеша не должны быть null");
        }
        for (String allowed : getCacheAreas(type)) {
            if (allowed.equals(area)) {
                storage.put(area + ":" + key, value);
                return true;
            }
        }
        return false;
    }

    /**
     * Creates a map suitable for a simple cache demonstration.
     * @return empty cache map
     */
    public Map<String, Object> createStorage() {
        return new LinkedHashMap<>();
    }
}
