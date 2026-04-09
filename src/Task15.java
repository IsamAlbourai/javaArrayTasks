public class Task15 {
    public static void main(String[] args) {

        int[] nums = {2, 3, 2, 2, 4, 2};

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 2) {
                sum += nums[i];
            }
        }


        if (sum == 8) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }
    }
}
