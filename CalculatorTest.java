import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import calculator.*;
import stack.*;

public class CalculatorTest {

    @Test
    public void testPostfixEvaluation() throws Exception {
        IStack<Integer> stack = new StackVector<>();
        IPostfixCalculator calc = new PostfixCalculator(stack);

        int result = calc.evaluate("1 2 + 4 * 3 +");
        assertEquals(15, result);
    }
}
