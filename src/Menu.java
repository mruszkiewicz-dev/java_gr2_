import java.util.Scanner;

public class Menu {
    private int wybor;

    private Scanner scanner = new Scanner(System.in);
    private Hotel system = new Hotel();
    private MenuPokojow menuPokojow = new MenuPokojow(scanner, system);
    private SystemRezerwacji systemRezerwacji = new SystemRezerwacji(system);
    private ObslugaMenu menuRezerwacji = new MenuRezerwacji(scanner, systemRezerwacji);

    public void uruchom() {
        do {
            try {
                System.out.println(
                        "=== SYSTEM REZERWACJI HOTELOWYCH ===\n" +
                        "1. Zarządzanie rezerwacjami\n" +
                        "2. Zarządzanie pokojami\n" +
                        "0. Wyjście z programu\n" +
                        "Wybierz opcję:");
                wybor = scanner.nextInt();
                scanner.nextLine();
                if (wybor == 1) {
                    zarzadzajRezerwacjami();
                } else if (wybor == 2) {
                    zarzadzajPokojami();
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
    private void zarzadzajRezerwacjami(){
        menuRezerwacji.uruchom();
    }
    private void zarzadzajPokojami(){
        menuPokojow.uruchom();
    }
}
