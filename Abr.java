
import java.util.*;

public class Abr {
    private int val;
    private Abr g, d;

    public Abr(int v) { val = v; g = null; d = null; }

    public Abr getNoeudD() { return d; }
    public Abr getNoeudG() { return g; }

    // insertion récursive d'un tableau
    public void ajoutR(int[] v) {
        for (int x : v) ajoutR(new Abr(x));
    }

    private void ajoutR(Abr n) {
        if (n == null) return;
        if (n.val < this.val) {
            if (this.g == null) this.g = n;
            else this.g.ajoutR(n);
        } else {
            if (this.d == null) this.d = n;
            else this.d.ajoutR(n);
        }
    }

    // insertion itérative en partant de la racine (this)
    public void ajoutI(int[] v) {
        for (int x : v) {
            Abr cur = this;
            while (true) {
                if (x < cur.val) {
                    if (cur.g == null) { cur.g = new Abr(x); break; }
                    else cur = cur.g;
                } else {
                    if (cur.d == null) { cur.d = new Abr(x); break; }
                    else cur = cur.d;
                }
            }
        }
    }

    // affichage récursif
    public void affichR() {
        if (g != null) g.affichR();
        System.out.print(val + " ");
        if (d != null) d.affichR();
    }

    // affichage itératif
    public void affichI() {
        Stack<Abr> st = new Stack<>();
        Abr cur = this;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) {
                st.push(cur);
                cur = cur.g;
            }
            cur = st.pop();
            System.out.print(cur.val + " ");
            cur = cur.d;
        }
    }

    // test
    public static void main(String[] args) {
        int[] tab = {20, 10, 45, 30, 5, 15};
        Abr root = new Abr(tab[0]);
        root.ajoutR(Arrays.copyOfRange(tab,1,tab.length)); // on utilise la méthode récursive
        System.out.print("Affichage récursif: ");
        root.affichR();
        System.out.println();
        System.out.print("Affichage itératif: ");
        root.affichI();
        System.out.println();

        // test ajoutI
        Abr root2 = new Abr(tab[0]);
        root2.ajoutI(Arrays.copyOfRange(tab,1,tab.length));
        System.out.print("AjoutI puis affichR: ");
        root2.affichR();
        System.out.println();
    }
}
