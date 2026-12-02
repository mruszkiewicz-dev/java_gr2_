public class GoscBiznesowy extends Gosc{

    public GoscBiznesowy(String imie, String nazwisko, String telefon) {
        super(imie, nazwisko, telefon);
    }

    @Override
    public double getZnizka() {
        return 0.1;
    }
}
