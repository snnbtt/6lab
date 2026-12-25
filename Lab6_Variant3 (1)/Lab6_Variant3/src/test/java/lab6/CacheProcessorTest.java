package lab6;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests cache area reading and the simple map-based cache.
 */
class CacheProcessorTest {
    private CacheProcessor processor;

    @Cache({"users", "orders"})
    static class SeveralAreas {
    }

    @Cache
    static class EmptyAreas {
    }

    /**
     * Creates a fresh cache processor before each test.
     */
    @BeforeEach
    void setUp() {
        processor = new CacheProcessor();
    }

    /**
     * Checks that all named cache areas are read correctly.
     */
    @Test
    void readsSeveralCacheAreas() {
        assertArrayEquals(new String[]{"users", "orders"},
                processor.getCacheAreas(SeveralAreas.class));
    }

    /**
     * Checks that an empty annotation does not store data in the cache.
     */
    @Test
    void emptyAreasDoNotEnableCaching() {
        Map<String, Object> storage = processor.createStorage();
        boolean stored = processor.putIfEnabled(
                EmptyAreas.class, "users", "u1", "Иван", storage);

        assertFalse(stored);
        assertTrue(storage.isEmpty());
    }

    /**
     * Checks that a value can be stored in an allowed cache area.
     */
    @Test
    void storesValueInNamedCacheArea() {
        Map<String, Object> storage = processor.createStorage();
        boolean stored = processor.putIfEnabled(
                SeveralAreas.class, "users", "u1", "Иван", storage);

        assertTrue(stored);
        assertEquals("Иван", storage.get("users:u1"));
    }

    /**
     * Checks that a name not listed in @Cache is rejected.
     */
    @Test
    void rejectsUnknownCacheArea() {
        Map<String, Object> storage = processor.createStorage();
        assertFalse(processor.putIfEnabled(
                SeveralAreas.class, "products", "p1", "Товар", storage));
        assertTrue(storage.isEmpty());
    }
}
