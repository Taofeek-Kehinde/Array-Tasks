import java.util.Scanner;

public class TaskTwo {

    public static int[] TaskTwo(Scanner inputCollector) {
        int[] numbers = new int[10];
        for (int index = 0; index < 10; index++) {
            numbers[index] = inputCollector.nextInt();
        }
        return numbers;
    }

    public static int[] reverseArray(int[] array) {
        int[] reversedArrayNumber = new int[array.length];
        for (int count = 0; count < array.length; count++) {
            reversedArrayNumber[count] = array[array.length - 1 - count];
        }
        return reversedArrayNumber;
    }

}

