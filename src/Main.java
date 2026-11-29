import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String args[]){
        ArrayList<Aufgabe> taskList = new ArrayList<>();

        while (true) {

            System.out.println("Wähle eine Option aus:");
            System.out.println("1. Neue Aufgabe hinzufügen");
            System.out.println("2. Alle Aufgaben zeigen");
            System.out.println("3. Aufgabe als fertig markieren");
            System.out.println("4. Programm beenden");

            Scanner optionScanner = new Scanner(System.in);
            Scanner titleScanner = new Scanner(System.in);

            System.out.print("Option: ");
            int option = optionScanner.nextInt();

            if (option == 1) {
                System.out.print("Titel eingeben: ");
                String title = titleScanner.nextLine();

                Aufgabe a = new Aufgabe(title);

                taskList.add(a);

                System.out.println("Neue Aufgabe: \"" + a.title + "\"");
            } else if (option == 2) {
                if (taskList.size() == 0) {
                    System.out.println("Keine Aufgaben.");
                }
                else {
                    System.out.println("Alle Aufgaben:");
                    for (int i = 0; i < taskList.size(); i++) {
                        System.out.println((i + 1) + ". " + taskList.get(i).title + "; Fertig: " + taskList.get(i).isDone);
                    }
                }
            } else if (option == 3) {
                if (taskList.size() == 0) {
                    System.out.println("Keine Aufgaben.");
                }
                else {
                    System.out.println("Alle Aufgaben:");
                    for (int i = 0; i < taskList.size(); i++) {
                        System.out.println((i + 1) + ". " + taskList.get(i).title);
                    }

                    System.out.print("Welche Aufgabe ist fertig:");
                    int number = optionScanner.nextInt();

                    if (number >= 1 && number <= taskList.size()) {
                        Aufgabe a = taskList.get(number - 1);
                        a.isDone = true;
                        System.out.println("Aufgabe \"" + a.title + "\" ist fertig.");
                    } else {
                        System.out.println("Falsche Nummer.");
                    }
                }
            } else if (option == 4) {
                System.out.println("Das Programm ist beendet.");
                break;
            } else {
                System.out.println("Falsche Option.");
            }

        }
    }
}
