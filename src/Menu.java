import java.util.Scanner;

public class Menu {
    private int wybor;

    private Scanner scanner = new Scanner(System.in);

    public void uruchom() {
        do {
            try {
                System.out.println("" +
                        "=== SYSTEM REZERWACJI HOTELOWYCH ===\n" +
                        "1. Nowa rezerwacja\n" +
                        "2. Zarządzanie rezerwacjami\n" +
                        "3. Zarządzanie pokojami\n" +
                        "4. Wyjście z programu\n" +
                        "Wybierz opcję:");
                wybor = scanner.nextInt();
                if (wybor == 1) {
                    nowaRezerwacja();
                } else if (wybor == 2) {
                    zarzadzajRezerwacjami();
                } else if (wybor == 3) {
                    zarzadzajPokojami();
                } else if (wybor == 4) {
                    System.out.println("Koniec programu");
                } else {
                    System.out.println("Nieprawidłowa opcja!");
                }
            } catch (Exception e) {
                System.out.println("Błąd! Podaj liczbę od 1 do 4.");
                scanner.nextLine();
                wybor = 0;
            }
        } while (wybor != 4);
    }
    private void nowaRezerwacja()
    private void zarzadzajRezerwacjami()
    private void zarzadzajPokojami()
}
