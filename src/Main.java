import java.util.Scanner;

public class Main {
    public static void main(String args[]){
        while (true) {

            System.out.println("Wähle eine Option aus:");
            System.out.println("1. Neue Aufgabe hinzufügen");
            System.out.println("2. Alle Aufgaben zeigen");
            System.out.println("3. Aufgabe als fertig markieren");
            System.out.println("4. Programm beenden");

            Scanner scanner = new Scanner(System.in);

            System.out.print("Option: ");
            int option = scanner.nextInt();

            if (option == 1) {

            } else if (option == 2) {

            } else if (option == 3) {

            } else if (option == 4) {
                System.out.println("Das Programm ist beendet.");
                break;
            } else {
                System.out.println("Falsche Option.");
            }

        }
    }
}
