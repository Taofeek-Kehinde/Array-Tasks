import org.junit.Test;
import static org.junit.Assert.*;

public class TestTaskTwo {
    @Test
    public void testReverse() {
        assertArrayEquals(new int[]{3,2,1}, TaskTwo.reverseArray(new int[]{1,2,3}));
        assertArrayEquals(new int[]{5,4,3,2,1}, TaskTwo.reverseArray(new int[]{1,2,3,4,5}));
        assertArrayEquals(new int[]{1}, TaskTwo.reverseArray(new int[]{1}));
    }
}
