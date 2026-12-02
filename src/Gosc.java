abstract public class Gosc {
    private String imie;
    private String nazwisko;
    private String telefon;

    public Gosc(String imie, String nazwisko, String telefon)
    {
        this.imie = imie;
        this.nazwisko =  nazwisko;
        this.telefon = telefon;
    }

    public String getImie() {return imie;}
    public String getNazwisko() {return nazwisko;}
    public String getTelefon() {return telefon;}

    public abstract double getZnizka();

    @Override
    public String toString() {
        return imie + " " + nazwisko + " (tel: " + telefon + ", zniżka: " + (getZnizka() * 100) + "%)";
    }
}
