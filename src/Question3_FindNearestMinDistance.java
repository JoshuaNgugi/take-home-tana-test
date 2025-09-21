package src;
public class Question3_FindNearestMinDistance {

    public static int findNearestMinDistance(int[] arr) {
        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("Array must contain min of 2 elements");
        }

        // Find min
        int min = Integer.MAX_VALUE;
        for (int num : arr) {
            if (num < min) {
                min = num;
            }
        }

        // Find nearest distance between occurrences of min
        int lastIndex = -1;
        int minDistance = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == min) {
                if (lastIndex != -1) {
                    minDistance = Math.min(minDistance, i - lastIndex);
                }
                lastIndex = i;
            }
        }
        return minDistance;
    }
}
