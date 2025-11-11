
public class BiduleImp1 implements Bidule {
    private String save;

    @Override
    public double map(double x) {
        return 2 * x;
    }

    @Override
    public int combine(int x, int y) {
        return x + y;
    }

    @Override
    public void put(String s) {
        save = s;
    }

    public String get() {
        return save;
    }
}
