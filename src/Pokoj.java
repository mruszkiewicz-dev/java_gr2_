public abstract class Pokoj implements Comparable<Pokoj> {

    private int numer;
    private int pojemnosc;
    private double cenaZaNoc;
    private StatusPokoju status;

    public Pokoj(int numer, int pojemnosc, double cenaZaNoc) {
        this.numer = numer;
        this.pojemnosc = pojemnosc;
        this.cenaZaNoc = cenaZaNoc;
        this.status = StatusPokoju.CZYSTY;
    }

    public int getNumer() {
        return numer;
    }

    public int getPojemnosc() {
        return pojemnosc;
    }

    public double getCenaZaNoc() {
        return cenaZaNoc;
    }

    public StatusPokoju getStatus() {
        return status;
    }

    public void setCenaZaNoc(double cenaZaNoc) {
        this.cenaZaNoc = cenaZaNoc;
    }

    public void setStatus(StatusPokoju status) {
        this.status = status;
    }

    public abstract String getRodzaj();

    public boolean czyDostepnyTechnicznie(){
        if(status != StatusPokoju.AWARIA)
            return true;
        else{
            return false;
        }
    }

    @Override
    public String toString() {
        return "Numer pokoju: " + numer +
                " | Rodzaj: " + getRodzaj() +
                " | Pojemność: " + pojemnosc +
                " | Cena za noc: " + cenaZaNoc + " zł" +
                " | Status: " + status;
    }

    @Override
    public int compareTo(Pokoj pokoj) {
        if (this.numer < pokoj.getNumer()) {
            return -1;
        } else if (this.numer > pokoj.getNumer()) {
            return 1;
        } else {
            return 0;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Pokoj)) {
            return false;
        }

        Pokoj pokoj = (Pokoj) o;

        return this.numer == pokoj.getNumer();
    }

    @Override
    public int hashCode() {
        return numer;
    }
}