
public class CalculatorTest {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        // Test addition
        check("Addition", calculator.add(10, 5), 15);

        // Test subtraction
        check("Subtraction", calculator.subtract(10, 5), 5);

        // Test multiplication
        check("Multiplication", calculator.multiply(10, 5), 50);

        // Test negative numbers
        check("Negative Addition", calculator.add(-5, 3), -2);

        System.out.println("All tests passed successfully!");
    }

    public static void check(String testName, int actual, int expected) {

        if (actual != expected) {
            throw new AssertionError(
                testName + " failed. Expected: " + expected
                + ", but got: " + actual
            );
        }

        System.out.println(testName + " test passed");
    }
}
