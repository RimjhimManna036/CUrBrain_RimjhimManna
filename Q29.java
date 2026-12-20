
import java.util.Scanner;

public class Q29 {

    public static boolean validateClickstream(String target, String stream) {

        int i = 0;
        int j = 0;

        while (i < target.length() && j < stream.length()) {

            if (target.charAt(i) == stream.charAt(j)) {
                i++;
            }

            j++;
        }

        return i == target.length();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the target sequence:");
        String target = sc.nextLine();

        System.out.println("Enter the event stream:");
        String stream = sc.nextLine();

        boolean result = validateClickstream(target, stream);

        System.out.println("Result: " + result);

        sc.close();
    }
}
