public class GoscIndywidualny extends Gosc{
    public GoscIndywidualny(String imie, String nazwisko, String telefon) {
        super(imie, nazwisko, telefon);
    }

    @Override
    public double getZnizka() {
        return 0.0;
    }
}
