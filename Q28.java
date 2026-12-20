
import java.util.Scanner;

public class Q28 {

    public static boolean isReturnToBase(String log) {

        int left = 0;
        int right = log.length() - 1;

        while (left < right) {

            while (left < right &&
                   "NSEW".indexOf(log.charAt(left)) == -1) {
                left++;
            }

            while (left < right &&
                   "NSEW".indexOf(log.charAt(right)) == -1) {
                right--;
            }

            if (log.charAt(left) != log.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the drone flight path:");
        String log = sc.nextLine();

        boolean result = isReturnToBase(log);

        System.out.println("Result: " + result);

        sc.close();
    }
}
