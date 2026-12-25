package lab6;

/**
 * Reads values stored in the {@link Two} annotation.
 */
public class TwoProcessor {
    /**
     * Prints both annotation properties.
     * @param type class to inspect
     * @return formatted annotation values
     */
    public String readValues(Class<?> type) {
        if (type == null) {
            throw new IllegalArgumentException("Класс не должен быть null");
        }
        Two annotation = type.getAnnotation(Two.class);
        if (annotation == null) {
            return "Аннотация @Two не найдена";
        }
        String result = "first = " + annotation.first() + ", second = " + annotation.second();
        System.out.println(result);
        return result;
    }
}
