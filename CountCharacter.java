import java.util.Scanner;

public class CountCharacter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str ="Road to Olympia";

        System.out.print("Enter Character ");
        char c = scanner.next().charAt(0);

        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == c) {
                count++;
            }
        }
        System.out.println("Số lần xuất hiện của '" + c + "' là: " + count);

        scanner.close();
    }
}