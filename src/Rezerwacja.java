public class Rezerwacja {
    private int id;
    private static int licznikId = 1;
    private static int licznikRezerwacji = 0;
    private int liczbaOsob;
    private double cenaCalkowita;

    private String dataOd;
    private String dataDo;

    private Pokoj pokoj;
    private Gosc osoba;
    private Pakiet pakiet;
    private RodzajPlatnosci platnosc;


    public Rezerwacja (int liczbaOsob, String dataOd, String dataDo, Pokoj pokoj, Gosc osoba, Pakiet pakiet, RodzajPlatnosci platnosc)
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
       // przeliczCene();
    }

    public int getId() {return id;}
    public static int getLicznikRezerwacji() {return licznikRezerwacji;}
    public static void zmniejszLicznikRezerwacji() {if (licznikRezerwacji > 0) licznikRezerwacji--;};
    public int getLiczbaOsob() {return liczbaOsob;}
    public double getCenaCalkowita() {return cenaCalkowita;}
    public String getDataOd() {return dataOd;}
    public String getDataDo() {return dataDo;}
    public Pokoj getPokoj() {return pokoj;}
    public Gosc getOsoba() {return osoba;}
    public Pakiet getPakiet() {return pakiet;}
    public RodzajPlatnosci getPlatnosc() {return platnosc;}

}

