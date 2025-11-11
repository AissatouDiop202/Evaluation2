
public class BiduleImp2 implements Bidule {
    private String save;

    @Override
    public double map(double x) {
        return Math.sqrt(x);
    }

    @Override
    public int combine(int x, int y) {
        return x / y;
    }

    @Override
    public void put(String chaine) {
        save = chaine;
    }

    public String get() {
        return save;
    }
}
