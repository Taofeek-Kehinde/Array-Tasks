
import java.util.Scanner;

public class TaskThree {

    public static int[] TaskThree(Scanner inputCollector) {
        int[] numbers = new int[10];
        for (int index = 0; index < 10; index++) {
            numbers[index] = inputCollector.nextInt();
        }
        return numbers;
    }

    public static int[] removeEven(int[] numbers) {
        int oddCount = 0;
        for (int num : numbers) {
            if (num % 2!= 0) {
                oddCount++;
            }
        }

        
        int[] odds = new int[oddCount];
        int index = 0;
        for (int num : numbers) {
            if (num % 2!= 0) {
                odds[index] = num;
                index++;
            }
        }
        return odds;
    }
}
