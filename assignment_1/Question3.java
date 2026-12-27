package assignment_1;

import java.util.Arrays;

public class Question3 {

    // Question 3: Remove a specific element from an array
    public static int[] removeElement(int[] arr, int value) {

        int index = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            return arr.clone();
        }

        int[] result = new int[arr.length - 1];

        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != index) {
                result[j++] = arr[i];
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        arr = removeElement(arr, 30);

        System.out.println("Array after removal: "
                + Arrays.toString(arr));
    }
}
