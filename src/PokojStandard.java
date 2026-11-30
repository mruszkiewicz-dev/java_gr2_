public class PokojStandard extends Pokoj {

    public PokojStandard(int numer, int pojemnosc, double cenaZaNoc) {
        super(numer, pojemnosc, cenaZaNoc);
    }

    @Override
    public String getRodzaj() {
        return "Standard";
    }
}