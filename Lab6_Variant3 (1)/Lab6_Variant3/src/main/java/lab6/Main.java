package lab6;

import java.util.Map;

/**
 * Demonstrates all annotation processors from laboratory work 6.
 */
public class Main {
    /**
     * Starts the demonstration of annotations and their processors.
     * @param args command-line arguments
     * @throws ReflectiveOperationException if reflective invocation fails
     */
    public static void main(String[] args) throws ReflectiveOperationException {
        DemoData data = new DemoData();

        System.out.println("=== 1. Аннотация @Invoke ===");
        new InvokeProcessor().invokeMarkedMethods(data);

        System.out.println("\n=== 2. Аннотация @Default ===");
        new DefaultProcessor().printDefaultClass(DemoData.class);

        System.out.println("\n=== 3. Аннотация @ToString ===");
        System.out.println(new ToStringProcessor().makeString(data));

        System.out.println("\n=== 4. Аннотация @Validate ===");
        new ValidateProcessor().getValidatedClasses(DemoData.class);

        System.out.println("\n=== 5. Аннотация @Two ===");
        new TwoProcessor().readValues(DemoData.class);

        System.out.println("\n=== 6. Аннотация @Cache ===");
        CacheProcessor cacheProcessor = new CacheProcessor();
        cacheProcessor.printCacheAreas(DemoData.class);
        Map<String, Object> storage = cacheProcessor.createStorage();
        boolean saved = cacheProcessor.putIfEnabled(
                DemoData.class, "users", "user1", "Снежана", storage);
        System.out.println("Запись в кеш выполнена: " + saved);
        System.out.println("Содержимое кеша: " + storage);
    }
}
