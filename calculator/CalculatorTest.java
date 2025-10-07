import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    
    @Test 
    void testAddition() {
        assertEquals(5.0, Calculator.Add(2.0, 3.0), 0.0001);
    }
}
