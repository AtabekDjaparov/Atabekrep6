import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine().toLowerCase();
        String[] words = text.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            result += words[i].substring(0, 1).toUpperCase()
                    + words[i].substring(1) + " ";
        }

        System.out.println(result.trim());
    }
}