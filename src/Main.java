import java.util.Scanner;

public class Main {
    public static void main(String args[]){
        while (true) {

            System.out.println("Wähle eine Option aus:");
            System.out.println("1. Neue Aufgabe hinzufügen");
            System.out.println("2. Alle Aufgaben zeigen");
            System.out.println("3. Aufgabe als fertig markieren");
            System.out.println("4. Programm beenden");

            Scanner optionScanner = new Scanner(System.in);
            Scanner titelScanner = new Scanner(System.in);

            System.out.print("Option: ");
            int option = optionScanner.nextInt();

            if (option == 1) {
                System.out.print("Titel eingeben: ");
                String titel = titelScanner.nextLine();

                Aufgabe a = new Aufgabe(titel);
                System.out.println("Neue Aufgabe: " + a.titel);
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
