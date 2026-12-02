import java.time.LocalDate;

public class SystemRezerwacji {
    private Hotel hotel;
    private Rezerwacja[] rezerwacje = new Rezerwacja[100];
    private Gosc[] goscie = new Gosc[100];

    public SystemRezerwacji(Hotel hotel) {
        this.hotel = hotel;
        goscie[0] = new GoscIndywidualny("Jan", "Kowalski", "501-200-300");
        goscie[1] = new GoscIndywidualny("Anna", "Nowak", "502-300-400");
        goscie[2] = new GoscBiznesowy("Piotr", "Zieliński", "601-100-200");
        goscie[3] = new GoscBiznesowy("Marta", "Wiśniewska", "602-200-300");
        rezerwacje[0] = new Rezerwacja(2, LocalDate.of(2026, 12, 10), LocalDate.of(2026, 12, 13),
                hotel.znajdzPokoj(101), goscie[0], Pakiet.ZE_SNIADANIEM, RodzajPlatnosci.KARTA);
        rezerwacje[1] = new Rezerwacja(1, LocalDate.of(2026, 12, 15), LocalDate.of(2026, 12, 17),
                hotel.znajdzPokoj(201), goscie[2], Pakiet.ALL_INCLUSIVE, RodzajPlatnosci.PRZELEW);
    }

    public Rezerwacja[] pobierzWszystkieRezerwacje()
    {
        int liczba = 0;
        for(int i = 0; i < rezerwacje.length; i++)
        {
            if(rezerwacje[i] != null)
                liczba++;
        }

        Rezerwacja[] wynik = new Rezerwacja[liczba];
        int indeks = 0;

        for(int i = 0; i < rezerwacje.length; i++)
        {
            if(rezerwacje[i] != null)
            {
                wynik[indeks] = rezerwacje[i];
                indeks++;
            }
        }
        return wynik;
    }

    public Rezerwacja[] filtrujPoNazwisku(String nazwisko) {
        int liczba = 0;
        for (int i = 0; i < rezerwacje.length; i++) {
            if (rezerwacje[i] != null && rezerwacje[i].getOsoba().getNazwisko().compareToIgnoreCase(nazwisko) == 0)
                liczba++;
        }

        Rezerwacja[] wynik = new Rezerwacja[liczba];

        int indeks = 0;
        for (int i = 0; i < rezerwacje.length; i++) {
            if (rezerwacje[i] != null && rezerwacje[i].getOsoba().getNazwisko().compareToIgnoreCase(nazwisko) == 0) {
                wynik[indeks] = rezerwacje[i];
                indeks++;
            }
        }
        return wynik;
    }
}
