package assignment_1;

import java.util.Arrays;

public class Question1 {

    // Question 1: Clone an array
    public static void main(String[] args) {

        int[] original = {10, 20, 30, 40, 50};

        int[] cloned = original.clone();

        System.out.println("Original Array: "
                + Arrays.toString(original));

        System.out.println("Cloned Array: "
                + Arrays.toString(cloned));
    }
}