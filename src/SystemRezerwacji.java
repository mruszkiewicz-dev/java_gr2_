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
        rezerwacje[0] = new Rezerwacja(2, 3, hotel.znajdzPokoj(101), goscie[0], Pakiet.ZE_SNIADANIEM);
        rezerwacje[1] = new Rezerwacja(1, 2, hotel.znajdzPokoj(201), goscie[2], Pakiet.ALL_INCLUSIVE);
    }

    public Hotel getHotel() {
        return hotel;
    }

    public Rezerwacja[] pobierzWszystkieRezerwacje() {
        int liczba = 0;
        for (int i = 0; i < rezerwacje.length; i++) {
            if (rezerwacje[i] != null)
                liczba++;
        }

        Rezerwacja[] wynik = new Rezerwacja[liczba];
        int indeks = 0;
        for (int i = 0; i < rezerwacje.length; i++) {
            if (rezerwacje[i] != null) {
                wynik[indeks] = rezerwacje[i];
                indeks++;
            }
        }
        return wynik;
    }

    public Rezerwacja[] filtrujPoNazwisku(String nazwisko) {
        int liczba = 0;
        for (int i = 0; i < rezerwacje.length; i++) {
            if (rezerwacje[i] != null && rezerwacje[i].getOsoba().getNazwisko().equals(nazwisko))
                liczba++;
        }

        Rezerwacja[] wynik = new Rezerwacja[liczba];
        int indeks = 0;
        for (int i = 0; i < rezerwacje.length; i++) {
            if (rezerwacje[i] != null && rezerwacje[i].getOsoba().getNazwisko().equals(nazwisko)) {
                wynik[indeks] = rezerwacje[i];
                indeks++;
            }
        }
        return wynik;
    }

    public Gosc[] pobierzGosci() {
        int liczba = 0;
        for (int i = 0; i < goscie.length; i++) {
            if (goscie[i] != null)
                liczba++;
        }

        Gosc[] wynik = new Gosc[liczba];
        int indeks = 0;
        for (int i = 0; i < goscie.length; i++) {
            if (goscie[i] != null) {
                wynik[indeks] = goscie[i];
                indeks++;
            }
        }
        return wynik;
    }

    public void dodajGoscia(Gosc gosc) {
        for (int i = 0; i < goscie.length; i++) {
            if (goscie[i] == null) {
                goscie[i] = gosc;
                return;
            }
        }
    }

    public Rezerwacja dodajRezerwacje(Gosc gosc, int numerPokoju, int liczbaOsob, int liczbaNocy, Pakiet pakiet) throws HotelException {
        Pokoj pokoj = hotel.pobierzPokoj(numerPokoju);

        if (!pokoj.czyDostepnyTechnicznie()) {
            throw new HotelException("Pokój " + numerPokoju + " ma awarię");
        }
        if (liczbaOsob > pokoj.getPojemnosc()) {
            throw new HotelException("Pokój mieści maksymalnie " + pokoj.getPojemnosc() + " osoby");
        }
        for (int i = 0; i < rezerwacje.length; i++) {
            if (rezerwacje[i] != null && rezerwacje[i].getPokoj().equals(pokoj)) {
                throw new HotelException("Pokój " + numerPokoju + " jest już zarezerwowany");
            }
        }
        for (int i = 0; i < rezerwacje.length; i++) {
            if (rezerwacje[i] == null) {
                rezerwacje[i] = new Rezerwacja(liczbaOsob, liczbaNocy, pokoj, gosc, pakiet);
                return rezerwacje[i];
            }
        }
        throw new HotelException("Brak miejsca na nowe rezerwacje");
    }

    public void usunRezerwacje(int id) throws HotelException {
        for (int i = 0; i < rezerwacje.length; i++) {
            if (rezerwacje[i] != null && rezerwacje[i].getId() == id) {
                rezerwacje[i] = null;
                Rezerwacja.zmniejszLicznikRezerwacji();
                return;
            }
        }
        throw new HotelException("Nie istnieje rezerwacja o ID " + id);
    }
}