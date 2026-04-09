public class Task13 {
    public static void main(String[] args) {

        int[] nums = {10, 3, 5, 6};

        int min = nums[0];
        int max = nums[0];

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
            if (nums[i] < min) {
                min = nums[i];
            }
        }

        int result = max - min;
        System.out.println("Big Difference: " + result);
    }
}