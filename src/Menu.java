import java.util.Scanner;

public class Menu {

private int wybor;
private Scanner scanner;
private Hotel system;
private MenuPokojow menuPokojow;
private SystemRezerwacji systemRezerwacji;
private ObslugaMenu menuRezerwacji;

public Menu(Scanner scanner, String nazwaHotelu) {
    this.scanner = scanner;
    this.system = new Hotel(nazwaHotelu);
    this.menuPokojow = new MenuPokojow(scanner, system);
    this.systemRezerwacji = new SystemRezerwacji(system);
    this.menuRezerwacji = new MenuRezerwacji(scanner, systemRezerwacji);
}


    public void uruchom() {
        do {
            try {
                System.out.print(
                    "=== SYSTEM REZERWACJI: " + system.getNazwa() + " ===\n" +
                    "1. Zarządzanie rezerwacjami\n" +
                    "2. Zarządzanie pokojami\n" +
                    "0. Powrót do wyboru hotelu\n" +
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
