package lab6;

import java.lang.reflect.Field;

/**
 * Reads and displays {@link Default} annotations.
 */
public class DefaultProcessor {
    /**
     * Gets the default class from a type annotation.
     * @param type class to inspect
     * @return default class, or null when annotation is absent
     */
    public Class<?> getDefaultClass(Class<?> type) {
        if (type == null) {
            throw new IllegalArgumentException("Класс не должен быть null");
        }
        Default annotation = type.getAnnotation(Default.class);
        return annotation == null ? null : annotation.value();
    }

    /**
     * Gets the default class from a field annotation.
     * @param field field to inspect
     * @return default class, or null when annotation is absent
     */
    public Class<?> getDefaultClass(Field field) {
        if (field == null) {
            throw new IllegalArgumentException("Поле не должно быть null");
        }
        Default annotation = field.getAnnotation(Default.class);
        return annotation == null ? null : annotation.value();
    }

    /**
     * Prints the default class attached to a type.
     * @param type class to inspect
     */
    public void printDefaultClass(Class<?> type) {
        Class<?> result = getDefaultClass(type);
        System.out.println(result == null ? "Аннотация @Default не найдена" : "Класс по умолчанию: " + result.getName());
    }
}
