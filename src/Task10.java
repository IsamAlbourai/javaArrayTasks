public class Task10 {
    public static void main(String[] args) {
        int[] nums = {4, 1, 4, 2, 3};

        int last = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 4) {
                last = i;
            }
        }

        for (int i = last + 1; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
