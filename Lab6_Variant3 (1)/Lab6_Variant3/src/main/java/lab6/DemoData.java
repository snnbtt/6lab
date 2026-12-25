package lab6;

/**
 * Example class used to demonstrate all six annotations.
 */
@Default(String.class)
@ToString
@Validate({String.class, Integer.class})
@Two(first = "Лабораторная работа 6", second = 3)
@Cache({"users", "orders"})
public class DemoData {
    /** Public information shown in the generated string. */
    private String name = "Пример";
    /** Numeric value shown in the generated string. */
    private int number = 25;
    /** Secret value excluded from the generated string. */
    @ToString(ToString.Mode.NO)
    private String password = "hidden";
    private boolean invoked;

    /**
     * Creates an empty demonstration object with preset values.
     */
    public DemoData() {
    }

    /**
     * Marks that automatic invocation took place.
     */
    @Invoke
    public void markInvoked() {
        invoked = true;
        System.out.println("Метод с @Invoke был вызван");
    }

    /**
     * Returns whether the marked method has been called.
     * @return true when called
     */
    public boolean isInvoked() {
        return invoked;
    }
}
