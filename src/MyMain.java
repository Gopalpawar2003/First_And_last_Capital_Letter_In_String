import java.util.Scanner;

public class MyMain {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter a word");
        String inputLetter = scanner.nextLine();

        FirstAndLastCapitalLetter.FirstAndLastCapitalLetter(inputLetter);

        scanner.close();
    }
}
