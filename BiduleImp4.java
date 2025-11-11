
public class BiduleImp4 implements Bidule {
    public double map(double x) {
        return x + 10;
    }

    public int combine(int x, int y) {
        return x - y;
    }

    public void put(String s) {
        System.out.println(s);
    }
}
