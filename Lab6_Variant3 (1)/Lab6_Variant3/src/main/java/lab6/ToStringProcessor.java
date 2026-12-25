package lab6;

import java.lang.reflect.Field;

/**
 * Builds an object's text representation using {@link ToString}.
 */
public class ToStringProcessor {
    /**
     * Creates a string from fields that are not excluded by @ToString.
     * Unannotated fields are included; fields marked NO are skipped.
     * @param object object to represent
     * @return generated text
     * @throws IllegalAccessException if a field cannot be read
     */
    public String makeString(Object object) throws IllegalAccessException {
        if (object == null) {
            throw new IllegalArgumentException("Объект не должен быть null");
        }
        Class<?> type = object.getClass();
        ToString classMode = type.getAnnotation(ToString.class);
        if (classMode != null && classMode.value() == ToString.Mode.NO) {
            return type.getSimpleName() + "{}";
        }

        StringBuilder result = new StringBuilder(type.getSimpleName()).append("{");
        boolean first = true;
        for (Field field : type.getDeclaredFields()) {
            ToString fieldMode = field.getAnnotation(ToString.class);
            if (fieldMode != null && fieldMode.value() == ToString.Mode.NO) {
                continue;
            }
            field.setAccessible(true);
            if (!first) result.append(", ");
            result.append(field.getName()).append("=").append(field.get(object));
            first = false;
        }
        return result.append("}").toString();
    }
}
