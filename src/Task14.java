public class Task14 {
    public static void main(String[] args) {

        int[] nums = {1, 2, 2, 6, 99, 99, 7, 3, 4};

        int sum = 0;
        boolean skip = false;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == 6) {
                skip = true;
                continue;
            }

            if (skip) {
                if (nums[i] == 7) {
                    skip = false;
                }
                continue;
            }

            sum += nums[i];
        }

        System.out.println("Sum: " + sum);
    }
}