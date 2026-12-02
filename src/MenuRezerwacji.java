import java.util.Scanner;

public class MenuRezerwacji implements ObslugaMenu{

    private Scanner scanner;
    private SystemRezerwacji system;

    public MenuRezerwacji(Scanner scanner, SystemRezerwacji system) {
        this.scanner = scanner;
        this.system = system;
    }

    @override
    public void uruchom()
    {
        int wybor;

        do {
                System.out.println(
                        "=== ZARZĄDZANIE REZERWACJAMI ===\n" +
                                "1. Wyświetl wszystkie rezerwacje\n" +
                                "2. Wyświetl szczegóły rezerwacji\n" +
                                "3. Dodaj nową rezerwację\n" +
                                "0. Powrót do menu głównego\n" +
                                "Wybierz opcję:");

                wybor = scanner.nextInt();

                if (wybor == 1){
                    wyswietlWszystkieRezerwacje();
                }
                else if (wybor == 2) {
                    wyswietlSzczegolyRezerwacji();
                }
                else if (wybor == 3) {
                    dodajNowaRezerwacje();
                }
                else if (wybor == 0) {

                }
                else{
                    System.out.println("Nieprawidlowa opcja!");
                }

        } while (wybor != 0);
    }

    private void wyswietlWszystkieRezerwacje(){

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
