import java.util.Scanner;
import java.time.DateTimeException;
import java.time.LocalDate;

public class MenuRezerwacji implements ObslugaMenu{

    private Scanner scanner;
    private SystemRezerwacji system;

    public MenuRezerwacji(Scanner scanner, SystemRezerwacji system) {
        this.scanner = scanner;
        this.system = system;
    }

    @Override
    public void uruchom()
    {
        int wybor;

        do {
                System.out.println(
                        "=== ZARZĄDZANIE REZERWACJAMI ===\n" +
                                "1. Wyświetl wszystkie rezerwacje\n" +
                                "2. Wyświetl szczegóły rezerwacji\n" +
                                "3. Dodaj nową rezerwację\n" +
                                "0. Powrót do menu głównego\n");

                wybor = wczytajLiczbe("Wybierz opcje:",0,3);
                if (wybor == 1) {
                    wyswietlWszystkieRezerwacje();
                } else if (wybor == 2) {
                    wyswietlSzczegolyRezerwacji();
                } else if (wybor == 3) {
                    dodajNowaRezerwacje();
                } else if (wybor == 0) {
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
                if(liczba >= min && liczba <=max){
                    return liczba;
                }
                System.out.println("Nieprawidłowa opcja! Podaj liczbę od " + min + " do " + max + ".");
            } catch (Exception e) {
                System.out.println("Błąd! Podaj poprawną liczbę.");
                scanner.nextLine();
            }
        }
    }

    private void wyswietlWszystkieRezerwacje(){
        Rezerwacja[] lista = system.pobierzWszystkieRezerwacje();

        if(lista.length == 0)
        {
            System.out.println("Brak rezerwacji");
            return;
        }

        System.out.println("=== WSZYSTKIE REZERWACJE (łącznie: " + Rezerwacja.getLicznikRezerwacji() + ") ===");
        for (int i = 0; i < lista.length; i++) {
            System.out.println(lista[i]);
        }
    }

    private void filtrujPoNazwisku(){

    }

    private void filtrujPoDacie(){

    }

    private void wyswietlSzczegolyRezerwacji(){

    }

    private void edytujRezerwacje(){

    }

    private void usunRezerwacje(){

    }

    private void dodajNowaRezerwacje(){

    }

    private void wybierzLubDodajGoscia()
    {

    }

    private void wybierzPakiet(){

    }

    private void wybierzPlatnosc(){

    }
}
