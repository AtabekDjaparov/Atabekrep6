import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine().trim();

        int count = 0;

        if (!text.isEmpty()) {
            String[] words = text.split("\\s+");
            count = words.length;
        }

        System.out.println("Words = " + count);
    }
}