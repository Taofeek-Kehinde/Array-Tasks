import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TestTaskOne {
    
    @Test
    @DisplayName("Test collecting 10 numbers from scanner")
    public void testCollectNumbers() {
        Scanner inputCollector = new Scanner("1 2 3 4 5 6 7 8 9 10");
        int[] result = TaskOne.collectNumbers(inputCollector);
        
        // Now you can use any assertion method
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, result);
        assertEquals(10, result.length);
        assertNotNull(result);
        // ... etc
    }
}
