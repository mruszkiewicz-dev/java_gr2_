import java.time.LocalDate;

public class Rezerwacja {
    private int id;
    private static int licznikId = 1;
    private static int licznikRezerwacji = 0;
    private int liczbaOsob;
    private double cenaCalkowita;

    private LocalDate dataOd;
    private LocalDate dataDo;

    private Pokoj pokoj;
    private Gosc osoba;
    private Pakiet pakiet;
    private RodzajPlatnosci platnosc;


    public Rezerwacja (int liczbaOsob, LocalDate dataOd, LocalDate dataDo, Pokoj pokoj, Gosc osoba, Pakiet pakiet, RodzajPlatnosci platnosc)
    {
        this.id = licznikId++;
        licznikRezerwacji++;
        this.liczbaOsob = liczbaOsob;
        this.dataOd = dataOd;
        this.dataDo = dataDo;
        this.pokoj = pokoj;
        this.osoba = osoba;
        this.pakiet = pakiet;
        this.platnosc = platnosc;
        this.cenaCalkowita = obliczCene(pokoj, dataOd, dataDo, liczbaOsob, osoba, pakiet);
    }

    public int getId() {return id;}
    public static int getLicznikRezerwacji() {return licznikRezerwacji;}
    public static void zmniejszLicznikRezerwacji() {if (licznikRezerwacji > 0) licznikRezerwacji--;};
    public int getLiczbaOsob() {return liczbaOsob;}
    public double getCenaCalkowita() {return cenaCalkowita;}
    public LocalDate getDataOd() {return dataOd;}
    public LocalDate getDataDo() {return dataDo;}
    public Pokoj getPokoj() {return pokoj;}
    public Gosc getOsoba() {return osoba;}
    public Pakiet getPakiet() {return pakiet;}
    public RodzajPlatnosci getPlatnosc() {return platnosc;}

    public static int obliczLiczbeNocy(LocalDate dataOd, LocalDate dataDo) {
        int liczbaNocy = 0;
        LocalDate aktualna = dataOd;

        while (aktualna.isBefore(dataDo)) {
            aktualna = aktualna.plusDays(1);
            liczbaNocy++;
        }

        return liczbaNocy;
    }

    public static double obliczDoplatePakietu(Pakiet pakiet)
    {
        if(pakiet == Pakiet.ZE_SNIADANIEM)
            return 50;
        else if(pakiet == Pakiet.ALL_INCLUSIVE)
            return 150;
        else
            return 0;
    }

    public static double obliczCene(Pokoj pokoj, LocalDate dataOd, LocalDate dataDo, int liczbaOsob, Gosc osoba, Pakiet pakiet)
    {
        int noce = obliczLiczbeNocy(dataOd, dataDo);
        double doplata = obliczDoplatePakietu(pakiet);
        double kwota = noce * ((pokoj.getCenaZaNoc() + doplata) * liczbaOsob);
        return kwota - (kwota * osoba.getZnizka());
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Gość: " + osoba.getImie() + " " + osoba.getNazwisko() +
                " | Pokój: " + pokoj.getNumer() +
                " | " + dataOd + " - " + dataDo +
                " | Cena: " + cenaCalkowita + " zł";
    }
}

