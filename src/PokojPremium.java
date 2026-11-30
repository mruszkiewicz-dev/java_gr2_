public class PokojPremium extends Pokoj{
    private boolean minibar;

    public PokojPremium(int numer, int pojemnosc, double cenaZaNoc, boolean minibar) {
        super(numer, pojemnosc, cenaZaNoc);
        this.minibar = minibar;
    }

    public boolean isMinibar() {
        return minibar;
    }

    @Override
    public String getRodzaj() {
        return "Premium";
    }

    @Override
    public String toString() {
        return super.toString() + " | Minibar: " + minibar;
    }
}