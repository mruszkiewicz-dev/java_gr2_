public class Rezerwacja {
    private static int licznikId = 1;
    private static int licznikRezerwacji = 0;

    private int id;
    private int liczbaOsob;
    private int liczbaNocy;
    private double cenaCalkowita;
    private Pokoj pokoj;
    private Gosc osoba;
    private Pakiet pakiet;

    public Rezerwacja(int liczbaOsob, int liczbaNocy, Pokoj pokoj, Gosc osoba, Pakiet pakiet) {
        this.id = licznikId++;
        licznikRezerwacji++;
        this.liczbaOsob = liczbaOsob;
        this.liczbaNocy = liczbaNocy;
        this.pokoj = pokoj;
        this.osoba = osoba;
        this.pakiet = pakiet;
        this.cenaCalkowita = obliczCene(pokoj, liczbaNocy, liczbaOsob, osoba, pakiet);
    }

    public int getId() {return id;}
    public Pokoj getPokoj() {return pokoj;}
    public Gosc getOsoba() {return osoba;}
    public static int getLicznikRezerwacji() {return licznikRezerwacji;}
    public static void zmniejszLicznikRezerwacji() {if (licznikRezerwacji > 0) licznikRezerwacji--;}

    public static double obliczDoplatePakietu(Pakiet pakiet) {
        if (pakiet == Pakiet.ZE_SNIADANIEM)
            return 50;
        else if (pakiet == Pakiet.ALL_INCLUSIVE)
            return 150;
        else
            return 0;
    }

    public static double obliczCene(Pokoj pokoj, int liczbaNocy, int liczbaOsob, Gosc osoba, Pakiet pakiet) {
        double doplata = obliczDoplatePakietu(pakiet);
        double kwota = liczbaNocy * ((pokoj.getCenaZaNoc() + doplata) * liczbaOsob);
        return kwota - (kwota * osoba.getZnizka());
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Gość: " + osoba.getImie() + " " + osoba.getNazwisko() +
                " | Pokój: " + pokoj.getNumer() +
                " | Osób: " + liczbaOsob +
                " | Nocy: " + liczbaNocy +
                " | Pakiet: " + pakiet +
                " | Cena: " + cenaCalkowita + " zł";
    }
}