package Java_self_study;

import java.util.Arrays;

public class CopyingCloningDemo {
    public static void main(String[] args) {
        int[] original = {1, 2, 3, 4, 5};

        int[] copy1 = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            copy1[i] = original[i];
        }

        int[] copy2 = Arrays.copyOf(original, original.length);

        int[] cloned = original.clone();

        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("Copied (manual): " + Arrays.toString(copy1));
        System.out.println("Copied (Arrays.copyOf): " + Arrays.toString(copy2));
        System.out.println("Cloned: " + Arrays.toString(cloned));
    }
}
