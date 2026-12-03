import java.util.Arrays;

public class Hotel {
    private String nazwa;
    private Pokoj[] pokoje = new Pokoj[50];

    public Hotel(String nazwa) {
        this.nazwa = nazwa;

        pokoje[0] = new PokojStandard(101, 2, 200);
        pokoje[1] = new PokojStandard(102, 3, 250);
        pokoje[2] = new PokojPremium(201, 2, 350, true);
        pokoje[3] = new PokojPremium(202, 4, 450, false);
    }


    public String getNazwa() {
        return nazwa;
    }

    public String listaPokojow() {
        Pokoj[] wynik = pobierzPokoje();

        Arrays.sort(wynik);

        String lista = "";

        for (int i = 0; i < wynik.length; i++) {
            lista = lista + wynik[i].toString() + "\n";
        }

        return lista;
    }

    public Pokoj znajdzPokoj(int numer) {
        for (int i = 0; i < pokoje.length; i++) {
            if (pokoje[i] != null && pokoje[i].getNumer() == numer) {
                return pokoje[i];
            }
        }

        return null;
    }

    public Pokoj pobierzPokoj(int numer) throws HotelException {
        Pokoj pokoj = znajdzPokoj(numer);

        if (pokoj == null) {
            throw new HotelException("Nie istnieje pokój o numerze " + numer);
        }

        return pokoj;
    }

    public boolean dodajPokoj(Pokoj pokoj) {
        if (pokoj == null) {
            return false;
        }

        for (int i = 0; i < pokoje.length; i++) {
            if (pokoje[i] != null && pokoje[i].hashCode() == pokoj.hashCode() && pokoje[i].equals(pokoj)) {
                return false;
            }
        }

        for (int i = 0; i < pokoje.length; i++) {
            if (pokoje[i] == null) {
                pokoje[i] = pokoj;
                return true;
            }
        }

        return false;
    }

    public Pokoj[] pobierzPokoje() {
        int liczba = 0;

        for (int i = 0; i < pokoje.length; i++) {
            if (pokoje[i] != null) {
                liczba++;
            }
        }

        Pokoj[] wynik = new Pokoj[liczba];
        int indeks = 0;

        for (int i = 0; i < pokoje.length; i++) {
            if (pokoje[i] != null) {
                wynik[indeks] = pokoje[i];
                indeks++;
            }
        }

        return wynik;
    }
    public String sortujPoCenie() {
        Pokoj[] wynik = pobierzPokoje();

        Arrays.sort(wynik, new PokojCenaComparator());

        String lista = "";

        for (int i = 0; i < wynik.length; i++) {
            lista = lista + wynik[i].toString() + "\n";
        }

        return lista;
    }



}