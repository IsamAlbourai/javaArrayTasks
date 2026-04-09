public class Task11 {
    public static void main(String[] args) {
        int[] nums = {1, 10, 10, 2};

        int[] result = new int[nums.length];
        int index = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 10) {
                result[index] = nums[i];
                index++;
            }
        }

        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
