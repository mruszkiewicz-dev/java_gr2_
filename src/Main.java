import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Menu[] hotele = new Menu[2];
        hotele[0] = new Menu(scanner, "Hotel Morze");
        hotele[1] = new Menu(scanner, "Hotel Góry");

        int wybor = -1;
        do {
            try {
                System.out.print(
                        "=== WYBÓR HOTELU ===\n" +
                                "1. Hotel Morze\n" +
                                "2. Hotel Góry\n" +
                                "0. Wyjście z programu\n" +
                                "Wybierz opcję:");
                wybor = scanner.nextInt();
                scanner.nextLine();
                if (wybor == 1 || wybor == 2) {
                    hotele[wybor - 1].uruchom();
                } else if (wybor == 0) {
                    System.out.println("Koniec programu");
                }
            } catch (Exception e) {
                System.out.println("Błąd! Podaj liczbę od 0 do 2.");
                scanner.nextLine();
                wybor = -1;
            }
        } while (wybor != 0);
    }
}