import java.util.Scanner;

public class TaskOne {

    public static int[] collectNumbers(Scanner inputCollector) {
        int[] numbers = new int[10];
        for (int index = 0; index < 10; index++) {
            numbers[index] = inputCollector.nextInt();
        }
        return numbers;
    }
    
    public static void main(String[] args) {
        int[] result = collectNumbers(new Scanner(System.in));
    }
}
