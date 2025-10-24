package Arrays;

public class MaxArray {
    public static void main(String[] args) {
        int[] arr = {10, 8, 430, 12, 5, 56, 3, 78};
        int n = arr.length;
        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max=arr[i];
            }
        }
        System.out.println(max);
    }
}
