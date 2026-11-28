import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine().toLowerCase();
        String consonants = "bcdfghjklmnpqrstvwxyzбвгджзйклмнпрстфхцчшщ";
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            if (consonants.indexOf(text.charAt(i)) != -1) {
                count++;
            }
        }

        System.out.println("Согласные букквы = " + count);
        sc.close();
    }
}