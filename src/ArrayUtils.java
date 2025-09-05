public class ArrayUtils {

    public static int[] mergeSort(int[] array){
        mergeSortImpl(array, 0, array.length-1);
        return array;
    }

    private static void mergeSortImpl(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSortImpl(arr, left, mid);

            mergeSortImpl(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        System.arraycopy(arr, left, L, 0, n1);
        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static int binarySearch(int[] array, int target){
        int  low = 0;
        int high = array.length - 1;
        while (low <= high){
            int mid = low + (high - low) / 2;
            if (array[mid] == target){
                return mid;
            }
            else if (array[mid] < target){
                low = mid + 1;
            }
            else if (array[mid] > target){
                high = mid - 1;
            }
        }
        return -1;
    }
}
