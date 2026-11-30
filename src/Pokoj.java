public abstract  class Pokoj {
    private int numer;
    private int pojemnosc;
    private double cenaZaNoc;
    private StatusPokoju status;

    public Pokoj(int numer,int pojemnosc,double cenaZaNoc){
        this.numer = numer;
        this.pojemnosc = pojemnosc;
        this.cenaZaNoc = cenaZaNoc;
        this.status = StatusPokoju.CZYSTY;
    }
}
