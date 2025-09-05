import java.util.Arrays;
import java.util.Random;
import java.util.function.Predicate;
import java.util.stream.IntStream;

public class Main {
    public static final int ARRAY_LENGTH = 30;
    public static final int LOWER_BOUND = -20;
    public static final int UPPER_BOUND = 100;
    public static final int SEARCHING_FOR = 37;
    public static void main(String[] args) {

        int[] initialArray = IntStream.generate(() -> new Random().nextInt(LOWER_BOUND, UPPER_BOUND))
                .limit(ARRAY_LENGTH)
                .toArray();

        System.out.println("initial array :\n" + Arrays.toString(initialArray));

        int[] sortedArray = ArrayUtils.mergeSort(initialArray);

        System.out.println("sorted array :\n" + Arrays.toString(initialArray));

        int index = ArrayUtils.binarySearch(sortedArray, SEARCHING_FOR);

        Predicate<Integer> found = i -> i != -1;

        System.out.println("value " + SEARCHING_FOR +" was " +
                (found.test(index) ? "found at index " + index : "not found"));

    }
}
