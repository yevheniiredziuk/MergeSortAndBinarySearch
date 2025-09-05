public class ArrayUtils {

    public int[] mergeSort(int[] array){
        mergeSortImpl(array, 0, array.length-1);
        return array;
    }

    private void mergeSortImpl(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSortImpl(arr, left, mid);

            mergeSortImpl(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    private void merge(int[] arr, int left, int mid, int right) {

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
}
