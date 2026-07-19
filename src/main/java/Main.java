import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        final String EXIT = "exit";
        while (true) {
            System.out.print("$ ");
            String command = sc.nextLine();
            if (command.equals(EXIT)) {
                break;
            }
            System.out.printf("%s: command not found %n", command);
        }

    }
}
