import java.util.*;
public class DuplicateArray {
    public static void main(String[] args) {
        int[] arr = new int[10];
        Random random = new Random();

        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(10);
        }

        System.out.println(Arrays.toString(arr));
        System.out.println("Duplicates ");

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();

        for (int value : arr) {
            if (!seen.add(value)) {
                duplicates.add(value);
            }
        }

        if (duplicates.isEmpty()) {
            System.out.println("No duplicate");
        } else {
            for (int value : duplicates) {
                System.out.println(value);
            }
        }
    }

}