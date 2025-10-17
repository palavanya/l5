import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalculatorTest {

    private Calculator calc;

    @Before
    public void setUp() {
        calc = new Calculator();
    }

    @Test
    public void testAddition() {
        assertEquals("Addition failed", 15, calc.add(10, 5));
    }

    @Test
    public void testSubtraction() {
        assertEquals("Subtraction failed", 5, calc.subtract(10, 5));
    }

    @Test
    public void testMultiplication() {
        assertEquals("Multiplication failed", 50, calc.multiply(10, 5));
    }

    @Test
    public void testDivision() {
        assertEquals("Division failed", 2, calc.divide(10, 5));
    }
}
