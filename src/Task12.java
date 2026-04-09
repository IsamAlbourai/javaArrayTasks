public class Task12 {
    public static void main(String[] args) {
        int start = 1;
        int end = 10;

        String[] result = new String[end - start];

        for (int i = start; i < end; i++) {
            if (i % 15 == 0) {
                result[i - start] = "FizzBuzz";
            } else if (i % 3 == 0) {
                result[i - start] = "Fizz";
            } else if (i % 5 == 0) {
                result[i - start] = "Buzz";
            } else {
                result[i - start] = String.valueOf(i);
            }
        }

        for (String s : result) {
            System.out.print(s + " ");
        }
    }
}
