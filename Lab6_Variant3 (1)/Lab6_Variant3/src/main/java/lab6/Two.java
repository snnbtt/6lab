package lab6;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Stores one text and one integer parameter on a type.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Two {
    /**
     * Returns the text property.
     * @return first property
     */
    String first();

    /**
     * Returns the numeric property.
     * @return second property
     */
    int second();
}
