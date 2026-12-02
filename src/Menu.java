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
                System.out.println("" +
                        "=== SYSTEM REZERWACJI HOTELOWYCH ===\n" +
                        "1. Zarządzanie rezerwacjami\n" +
                        "2. Zarządzanie pokojami\n" +
                        "3. Wyjście z programu\n" +
                        "Wybierz opcję:");
                wybor = scanner.nextInt();
                if (wybor == 1) {
                    zarzadzajRezerwacjami();
                } else if (wybor == 2) {
                    zarzadzajPokojami();
                } else if (wybor == 3) {
                    System.out.println("Koniec programu");
                } else {
                    System.out.println("Nieprawidłowa opcja!");
                }
            } catch (Exception e) {
                System.out.println("Błąd! Podaj liczbę od 1 do 3.");
                scanner.nextLine();
                wybor = 0;
            }
        } while (wybor != 3);
    }
    private void zarzadzajRezerwacjami(){
        //MenuRezerwacji.uruchom();
    }
    private void zarzadzajPokojami(){
        menuPokojow.uruchom();
    }
}
