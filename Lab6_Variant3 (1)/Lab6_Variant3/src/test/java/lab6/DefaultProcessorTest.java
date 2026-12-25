package lab6;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests reading the @Default annotation.
 */
class DefaultProcessorTest {
    private DefaultProcessor processor;

    @Default(String.class)
    static class StringDefault {
    }

    @Default(Integer.class)
    static class IntegerDefault {
    }

    static class FieldDefault {
        @Default(Long.class)
        private String value;
    }

    /**
     * Creates a fresh processor before each test.
     */
    @BeforeEach
    void setUp() {
        processor = new DefaultProcessor();
    }

    /**
     * Checks default classes for several annotated types.
     * @param className class name used in the test
     * @param expected expected default class
     */
    @ParameterizedTest
    @CsvSource({"string,java.lang.String", "integer,java.lang.Integer"})
    void readsDefaultClassFromType(String className, String expected) {
        Class<?> target = className.equals("string") ? StringDefault.class : IntegerDefault.class;
        assertEquals(expected, processor.getDefaultClass(target).getName());
    }

    /**
     * Checks that reflection reads @Default from a field.
     * @throws NoSuchFieldException if the test field is missing
     */
    @Test
    void readsDefaultClassFromField() throws NoSuchFieldException {
        Field field = FieldDefault.class.getDeclaredField("value");
        assertEquals(Long.class, processor.getDefaultClass(field));
    }

    /**
     * Checks that a class without @Default returns null.
     */
    @Test
    void returnsNullWhenAnnotationIsMissing() {
        assertNull(processor.getDefaultClass(DefaultProcessorTest.class));
    }
}
