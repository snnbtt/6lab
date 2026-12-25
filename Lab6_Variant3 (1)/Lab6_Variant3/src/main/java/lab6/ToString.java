package lab6;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Controls whether a class or field is included in generated text.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD})
public @interface ToString {
    /**
     * Returns the inclusion mode.
     * @return YES to include or NO to exclude
     */
    Mode value() default Mode.YES;

    /** Possible field inclusion modes. */
    enum Mode {
        /** Include the field. */
        YES,
        /** Exclude the field. */
        NO
    }
}
