import java.util.Scanner;

public class MenuRezerwacji implements ObslugaMenu {

    private Scanner scanner;
    private SystemRezerwacji system;

    public MenuRezerwacji(Scanner scanner, SystemRezerwacji system) {
        this.scanner = scanner;
        this.system = system;
    }

    @Override
    public void uruchom() {
        int wybor;

        do {
            System.out.println(
                    "=== ZARZĄDZANIE REZERWACJAMI ===\n" +
                            "1. Wyświetl wszystkie rezerwacje\n" +
                            "2. Szukaj po nazwisku gościa\n" +
                            "3. Dodaj nową rezerwację\n" +
                            "4. Usuń rezerwację\n" +
                            "0. Powrót do menu głównego");

            wybor = wczytajLiczbe("Wybierz opcję: ", 0, 4);

            if (wybor == 1) {
                wyswietlWszystkieRezerwacje();
            } else if (wybor == 2) {
                szukajPoNazwisku();
            } else if (wybor == 3) {
                dodajNowaRezerwacje();
            } else if (wybor == 4) {
                usunRezerwacje();
            } else {
                System.out.println("Powrót do menu głównego");
            }
        } while (wybor != 0);
    }

    private int wczytajLiczbe(String komunikat, int min, int max) {
        while (true) {
            try {
                System.out.print(komunikat);
                int liczba = scanner.nextInt();
                scanner.nextLine();
                if (liczba >= min && liczba <= max) {
                    return liczba;
                }
                System.out.println("Nieprawidłowa opcja! Podaj liczbę od " + min + " do " + max + ".");
            } catch (Exception e) {
                System.out.println("Błąd! Podaj poprawną liczbę.");
                scanner.nextLine();
            }
        }
    }

    private void wypiszListeRezerwacji(Rezerwacja[] lista) {
        if (lista.length == 0) {
            System.out.println("Brak rezerwacji");
            return;
        }
        for (int i = 0; i < lista.length; i++) {
            System.out.println(lista[i]);
        }
    }

    private void wyswietlWszystkieRezerwacje() {
        System.out.println("=== REZERWACJE W TYM HOTELU (we wszystkich hotelach: " + Rezerwacja.getLicznikRezerwacji() + ") ===");
        wypiszListeRezerwacji(system.pobierzWszystkieRezerwacje());
    }

    private void szukajPoNazwisku() {
        System.out.print("Podaj nazwisko gościa: ");
        String nazwisko = scanner.nextLine();
        wypiszListeRezerwacji(system.filtrujPoNazwisku(nazwisko));
    }

    private void dodajNowaRezerwacje() {
        Gosc gosc = wybierzLubDodajGoscia();

        System.out.println(system.getHotel().listaPokojow());
        int numer = wczytajLiczbe("Podaj numer pokoju: ", 1, 1000);
        int liczbaOsob = wczytajLiczbe("Podaj liczbę osób: ", 1, 10);
        int liczbaNocy = wczytajLiczbe("Podaj liczbę nocy: ", 1, 30);
        Pakiet pakiet = wybierzPakiet();

        try {
            Rezerwacja rezerwacja = system.dodajRezerwacje(gosc, numer, liczbaOsob, liczbaNocy, pakiet);
            System.out.println("Dodano rezerwację: " + rezerwacja);
        } catch (HotelException e) {
            System.out.println("Nie udało się dodać rezerwacji: " + e.getMessage());
        }
    }

    private Gosc wybierzLubDodajGoscia() {
        Gosc[] goscie = system.pobierzGosci();

        for (int i = 0; i < goscie.length; i++) {
            System.out.println((i + 1) + ". " + goscie[i]);
        }
        System.out.println("0. Dodaj nowego gościa");

        int wybor = wczytajLiczbe("Wybierz gościa: ", 0, goscie.length);
        if (wybor > 0) {
            return goscie[wybor - 1];
        }

        System.out.print("Imię: ");
        String imie = scanner.nextLine();
        System.out.print("Nazwisko: ");
        String nazwisko = scanner.nextLine();
        System.out.print("Telefon: ");
        String telefon = scanner.nextLine();
        int typ = wczytajLiczbe("Typ gościa (1 - indywidualny, 2 - biznesowy): ", 1, 2);

        Gosc gosc;
        if (typ == 1) {
            gosc = new GoscIndywidualny(imie, nazwisko, telefon);
        } else {
            gosc = new GoscBiznesowy(imie, nazwisko, telefon);
        }
        system.dodajGoscia(gosc);
        return gosc;
    }

    private Pakiet wybierzPakiet() {
        System.out.println(
                "1. Tylko nocleg\n" +
                        "2. Ze śniadaniem (+50 zł za osobę/noc)\n" +
                        "3. All inclusive (+150 zł za osobę/noc)");
        int wybor = wczytajLiczbe("Wybierz pakiet: ", 1, 3);

        if (wybor == 1) {
            return Pakiet.TYLKO_NOCLEG;
        } else if (wybor == 2) {
            return Pakiet.ZE_SNIADANIEM;
        } else {
            return Pakiet.ALL_INCLUSIVE;
        }
    }

    private void usunRezerwacje() {
        wyswietlWszystkieRezerwacje();
        int id = wczytajLiczbe("Podaj ID rezerwacji do usunięcia: ", 1, 1000);

        try {
            system.usunRezerwacje(id);
            System.out.println("Rezerwacja " + id + " została usunięta.");
        } catch (HotelException e) {
            System.out.println(e.getMessage());
        }
    }
}