
import java.util.*;

public class EnsA {
    private ArrayList<Integer> liste;

    public EnsA() {
        liste = new ArrayList<>();
    }

    public EnsA(int a) {
        this(); add(a);
    }

    public EnsA(EnsA e) {
        this();
        for (int x : e.liste) liste.add(x);
    }

    public boolean isEmpty() {
        return liste.isEmpty();
    }

    public int cardinal() {
        return liste.size();
    }

    public boolean singleton() {
        return liste.size() == 1;
    }

    public String toString() {
        return liste.toString();
    }

    public boolean appartient(int a) {
        return liste.indexOf(a) != -1;
    }

    public void add(int a) {
        if (!appartient(a)) liste.add(a);
    }

    private void remove(int a) {
        Integer obj = Integer.valueOf(a); liste.remove(obj);
    }

    private int getE(int i) {
        return liste.get(i);
    }

    public EnsA union(EnsA e) {
        EnsA res = new EnsA(this);
        for (int x : e.liste) res.add(x);
        return res;
    }

    public EnsA inter(EnsA e) {
        EnsA res = new EnsA();
        for (int x : liste) if (e.appartient(x)) res.add(x);
        return res;
    }

    public EnsA diff(EnsA e) {
        EnsA res = new EnsA();
        for (int x : liste) if (!e.appartient(x)) res.add(x);
        return res;
    }

    public boolean inclus(EnsA e) {
        for (int x : liste) if (!e.appartient(x)) return false;
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof EnsA)) return false;
        EnsA e = (EnsA) o;
        if (this.cardinal() != e.cardinal()) return false;
        for (int x : liste) if (!e.appartient(x)) return false;
        return true;
    }

    // test program (correspond exactement à l'exercice)
    public static void main(String[] args) {
        EnsA e1 = new EnsA(3);
        System.out.println(e1);
        System.out.println(e1.appartient(4));
        e1 = e1.union(new EnsA(3));
        System.out.println(e1);
        e1 = e1.union(new EnsA(4));
        System.out.println(e1.cardinal());
        System.out.println(e1.singleton());
        System.out.println(e1);
        EnsA e2 = new EnsA(8);
        EnsA e12 = e2.union(e1);
        System.out.println(e1.inclus(e12));
        System.out.println(e12);
        EnsA e3 = new EnsA(e12);
        System.out.println(e3.equals(e12));
        System.out.println(e3);
        e3 = e3.diff(new EnsA(5));
        System.out.println(e3);
        e3 = e3.diff(new EnsA(3));
        System.out.println(e3);
        e3 = e3.union(new EnsA(9));
        System.out.println(e3);
        EnsA e4 = e3.inter(e12);
        System.out.println(e4);
        EnsA e5 = e3.diff(e4);
        System.out.println(e5);
        e5 = e3.diff(e12);
        System.out.println(e5);
        System.out.println(e3);
        System.out.println(e3.equals(e5));
        e4.add(9);
        System.out.println(e4);
        System.out.println(e3);
        System.out.println(e3.equals(e4));
    }
}
