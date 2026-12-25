package lab6;

import java.util.Arrays;

/**
 * Reads the class list stored in {@link Validate}.
 */
public class ValidateProcessor {
    /**
     * Returns and prints the classes listed in @Validate.
     * @param type annotated type
     * @return array of classes
     */
    public Class<?>[] getValidatedClasses(Class<?> type) {
        if (type == null) {
            throw new IllegalArgumentException("Класс не должен быть null");
        }
        Validate annotation = type.getAnnotation(Validate.class);
        if (annotation == null) {
            return new Class<?>[0];
        }
        Class<?>[] classes = annotation.value();
        System.out.println("Классы для проверки: " + Arrays.toString(classes));
        return classes;
    }
}
