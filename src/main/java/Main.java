import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        final String EXIT = "exit";
        final String ECHO = "echo";
        while (true) {
            System.out.print("$ ");
            String command = sc.nextLine();

            if (command.equals(EXIT)) {
                break;
            } else if (command.split(" ")[0].equals(ECHO)) { // should ensure that the first command is "echo"
                String output = command.substring(ECHO.length() + 1);
                System.out.println(output);
            } else {
                System.out.printf("%s: command not found %n", command);
            }

        }

    }
}
