import java.util.Comparator;

public class PokojCenaComparator implements Comparator<Pokoj> {

    @Override
    public int compare(Pokoj p1, Pokoj p2) {
        if (p1.getCenaZaNoc() < p2.getCenaZaNoc()) {
            return -1;
        } else if (p1.getCenaZaNoc() > p2.getCenaZaNoc()) {
            return 1;
        } else {
            return 0;
        }
    }
}