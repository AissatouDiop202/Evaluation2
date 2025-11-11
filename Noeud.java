
import java.util.*;

public class Noeud {
    public int val;
    public int g;
    public int d;
    public Noeud(int v) { val = v; g = -1; d = -1; }
    public String toString() { return "Val=" + val + " g=" + g + " d=" + d; }
}

 class AbrTableau {
    private static ArrayList<Noeud> TabAbr;

    // insertion itérative à partir d'un tableau t
    public static void inserI(int[] t) {
        TabAbr = new ArrayList<>();
        if (t == null || t.length == 0) return;
        TabAbr.add(new Noeud(t[0])); // racine index 0
        for (int i = 1; i < t.length; i++) {
            int v = t[i];
            int cur = 0;
            while (true) {
                if (v < TabAbr.get(cur).val) {
                    if (TabAbr.get(cur).g == -1) {
                        TabAbr.get(cur).g = TabAbr.size();
                        TabAbr.add(new Noeud(v));
                        break;
                    } else cur = TabAbr.get(cur).g;
                } else {
                    if (TabAbr.get(cur).d == -1) {
                        TabAbr.get(cur).d = TabAbr.size();
                        TabAbr.add(new Noeud(v));
                        break;
                    } else cur = TabAbr.get(cur).d;
                }
            }
        }
    }

    // insertion récursive : wrapper
    public static void inserR(int[] t) {
        TabAbr = new ArrayList<>();
        if (t == null || t.length == 0) return;
        TabAbr.add(new Noeud(t[0])); // racine
        for (int i = 1; i < t.length; i++) inserR(t[i], 0);
    }

    private static void inserR(int val, int racine) {
        Noeud n = TabAbr.get(racine);
        if (val < n.val) {
            if (n.g == -1) {
                n.g = TabAbr.size();
                TabAbr.add(new Noeud(val));
            } else inserR(val, n.g);
        } else {
            if (n.d == -1) {
                n.d = TabAbr.size();
                TabAbr.add(new Noeud(val));
            } else inserR(val, n.d);
        }
    }

    public static void AffichR(int racine) {
        if (TabAbr == null || TabAbr.size() == 0) return;
        if (racine == -1) return;
        Noeud n = TabAbr.get(racine);
        if (n.g != -1) AffichR(n.g);
        System.out.print(n.val + " ");
        if (n.d != -1) AffichR(n.d);
    }

    // test
    public static void main(String[] args) {
        int[] Tab = {20, 10, 45, 30, 5, 15};
        System.out.println("Insertion récursive:");
        inserR(Tab);
        System.out.println("Table TabAbr:");
        for (int i = 0; i < TabAbr.size(); i++) System.out.println(i + ": " + TabAbr.get(i));
        System.out.print("Affichage infixe: ");
        AffichR(0);
        System.out.println("\n\nInsertion itérative (reconstruit) :");
        inserI(Tab);
        for (int i = 0; i < TabAbr.size(); i++) System.out.println(i + ": " + TabAbr.get(i));
        System.out.print("Affichage infixe: ");
        AffichR(0);
        System.out.println();
    }
}
