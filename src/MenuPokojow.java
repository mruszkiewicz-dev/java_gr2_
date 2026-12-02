import java.util.Scanner;

public class MenuPokojow implements ObslugaMenu{

    private Scanner scanner;
    private Hotel system;

    public MenuPokojow(Scanner scanner, Hotel system) {
        this.scanner = scanner;
        this.system = system;

    }

    @Override
    public void uruchom() {

        int wybor;

        do {
            try {
                System.out.println(
                    "=== ZARZĄDZANIE POKOJAMI ===\n" +
                            "1. Wyświetl wszystkie pokoje\n" +
                            "2. Zmień status pokoju\n" +
                            "3. Dodaj nowy pokój\n" +
                            "4. Zmień cenę pokoju\n" +
                            "5. Sortuj pokoje według ceny\n" +
                            "0. Powrót do menu głównego\n" +
                            "Wybierz opcję:");

                wybor = scanner.nextInt();

                if (wybor == 1) {
                    wyswietlPokoje();
                } else if (wybor == 2) {
                    zmienStatus();
                } else if (wybor == 3) {
                    dodajPokoj();
                } else if (wybor == 4) {
                    zmienCene();
                } else if (wybor == 5) {
                    System.out.println(system.sortujPoCenie());
                } else if (wybor == 0) {
                    System.out.println("Powrót do menu głównego");
                } else {
                    System.out.println("Nieprawidłowa opcja!");
                }

            }  catch (HotelException e) {
            System.out.println(e.getMessage());
            wybor = -1;
            } catch (Exception e) {
                System.out.println("Błąd! Podaj poprawną liczbę.");
                scanner.nextLine();
                wybor = -1;
            }

        } while (wybor != 0);
    }

    private void wyswietlPokoje() {
        System.out.println(system.listaPokojow());
    }

    private void zmienStatus() throws HotelException {
        System.out.println(system.listaPokojow());
        System.out.println("Podaj numer pokoju:");

        int numer = scanner.nextInt();
        Pokoj pokoj = system.pobierzPokoj(numer);

        System.out.println("Aktualny status: " + pokoj.getStatus());

        System.out.println(
                "Wybierz nowy status:\n" +
                        "1. Czysty\n" +
                        "2. Brudny\n" +
                        "3. Awaria");

        int status = scanner.nextInt();

        if (status == 1) {
            pokoj.setStatus(StatusPokoju.CZYSTY);

            if (pokoj instanceof PokojPremium) {
                PokojPremium premium = (PokojPremium) pokoj;

                if (premium.isMinibar()) {
                    System.out.println("Pamiętaj o uzupełnieniu minibaru!");
                }
            }
        } else if (status == 2) {
            pokoj.setStatus(StatusPokoju.BRUDNY);
        } else if (status == 3) {
            pokoj.setStatus(StatusPokoju.AWARIA);
        } else {
            System.out.println("Nieprawidłowy status!");
            return;
        }

        System.out.println("Status pokoju został zmieniony.");
    }

    private void dodajPokoj() {
        System.out.println("Podaj numer pokoju:");
        int numer = scanner.nextInt();

        if (system.znajdzPokoj(numer) != null) {
            System.out.println("Pokój o podanym numerze już istnieje!");
            return;
        }

        System.out.println("Podaj maksymalną liczbę osób:");
        int pojemnosc = scanner.nextInt();

        System.out.println("Podaj cenę za noc:");
        double cena = scanner.nextDouble();

        if (numer <= 0 || pojemnosc <= 0 || cena <= 0) {
            System.out.println("Nieprawidłowe dane pokoju!");
            return;
        }

        System.out.println(
                "Wybierz rodzaj pokoju:\n" +
                        "1. Standard\n" +
                        "2. Premium");

        int rodzaj = scanner.nextInt();

        Pokoj pokoj;

        if (rodzaj == 1) {
            pokoj = new PokojStandard(numer, pojemnosc, cena);
        } else if (rodzaj == 2) {

            System.out.println(
                    "Czy pokój posiada minibar?\n" +
                            "1. Tak\n" +
                            "2. Nie");

            int wyborMinibar = scanner.nextInt();

            if (wyborMinibar != 1 && wyborMinibar != 2) {
                System.out.println("Nieprawidłowy wybór!");
                return;
            }

            boolean minibar = wyborMinibar == 1;

            pokoj = new PokojPremium(numer, pojemnosc, cena, minibar);

        } else {
            System.out.println("Nieprawidłowy rodzaj pokoju!");
            return;
        }

        if (system.dodajPokoj(pokoj)) {
            System.out.println("Pokój został dodany.");
        } else {
            System.out.println("Numer pokoju już istnieje lub brak miejsca.");
        }
    }

    private void zmienCene() throws HotelException {
        wyswietlPokoje();

        System.out.println("Podaj numer pokoju:");
        int numer = scanner.nextInt();

        Pokoj pokoj = system.pobierzPokoj(numer);

        System.out.println("Aktualna cena: " + pokoj.getCenaZaNoc());
        System.out.println("Podaj nową cenę:");

        double cena = scanner.nextDouble();

        if (cena <= 0) {
            System.out.println("Cena musi być większa od zera!");
            return;
        }

        pokoj.setCenaZaNoc(cena);

        System.out.println("Cena pokoju została zmieniona.");
    }






}