import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Scanner;

public class TestTaskOne {
    @Test
    public void testCollectNumbers() {
        String input = "1 2 3 4 5 6 7 8 9 10";
        Scanner scanner = new Scanner(input);
        int[] result = TaskOne.TaskOne(scanner);  
        
        assertEquals(10, result.length);
        assertEquals(1, result[0]);
        assertEquals(2, result[1]);
        assertEquals(3, result[2]);
        assertEquals(4, result[3]);
        assertEquals(5, result[4]);
        assertEquals(6, result[5]);
        assertEquals(7, result[6]);
        assertEquals(8, result[7]);
        assertEquals(9, result[8]);
        assertEquals(10, result[9]);
        
        System.out.println("Test passed!");
    }
}
