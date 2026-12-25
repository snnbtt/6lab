package lab6;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * Finds and invokes methods marked with {@link Invoke}.
 */
public class InvokeProcessor {
    /**
     * Invokes every zero-argument method marked with {@link Invoke}.
     * @param target object whose methods should be checked
     * @throws ReflectiveOperationException if reflection or invocation fails
     */
    public void invokeMarkedMethods(Object target) throws ReflectiveOperationException {
        if (target == null) {
            throw new IllegalArgumentException("Объект не должен быть null");
        }
        for (Method method : target.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(Invoke.class)) {
                if (method.getParameterCount() != 0) {
                    throw new IllegalArgumentException("Метод @Invoke не должен иметь параметры: " + method.getName());
                }
                method.setAccessible(true);
                try {
                    method.invoke(target);
                } catch (InvocationTargetException exception) {
                    throw new ReflectiveOperationException("Ошибка при вызове " + method.getName(), exception.getCause());
                }
            }
        }
    }
}
