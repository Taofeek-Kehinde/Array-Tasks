
import java.util.Scanner;

public class TaskFour {

    public static int[] TaskFour(Scanner inputCollector) {
        int[] numbers = new int[10];
        for (int index = 0; index < 10; index++) {
            numbers[index] = inputCollector.nextInt();
        }
        return numbers;
    }

    public static int[] removeOdd(int[] numbers) {
        int evenCount = 0;
        for (int num : numbers) {
            if (num % 2 == 0) {
                evenCount++;
            }
        }

        
        int[] even = new int[evenCount];
        int index = 0;
        for (int num : numbers) {
            if (num % 2== 0) {
                even[index] = num;
                index++;
            }
        }
        return even;
    }
}
