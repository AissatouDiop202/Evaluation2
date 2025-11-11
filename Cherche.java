
import java.util.*;

public class Cherche {
    public static long compSimple = 0;
    public static long compDichoRec = 0;
    public static long compDichoIt = 0;

    // recherche simple
    public static int ChercheSimple(int[] T, int val, int deb, int fin) {
        compSimple = 0;
        for (int i = deb; i <= fin; i++) {
            compSimple++;
            if (T[i] == val) return i;
        }
        return -1;
    }

    // dichotomie récursive
    public static int ChercheDichoRec(int[] T, int val, int deb, int fin) {
        compDichoRec++;
        if (deb > fin) return -1;
        int mid = (deb + fin) / 2;
        if (T[mid] == val) return mid;
        else if (val < T[mid]) return ChercheDichoRec(T, val, deb, mid - 1);
        else return ChercheDichoRec(T, val, mid + 1, fin);
    }

    // wrapper qui réinitialise le compteur
    public static int ChercheDichoRecWrapper(int[] T, int val, int deb, int fin) {
        compDichoRec = 0;
        return ChercheDichoRec(T, val, deb, fin);
    }

    // dichotomie itérative
    public static int ChercheDichoIt(int[] T, int val, int deb, int fin) {
        compDichoIt = 0;
        int lo = deb, hi = fin;
        while (lo <= hi) {
            compDichoIt++;
            int mid = (lo + hi) / 2;
            if (T[mid] == val) return mid;
            else if (val < T[mid]) hi = mid - 1;
            else lo = mid + 1;
        }
        return -1;
    }

    // test: génère tableau trié aléatoirement et recherche 10 valeurs
    public static void main(String[] args) {
        Random r = new Random(12345);
        int N = 10000;
        int[] tab = new int[N];
        for (int i = 0; i < N; i++) tab[i] = r.nextInt(20000);
        Arrays.sort(tab);

        // on cherche 10 valeurs aléatoires (certaines peuvent être absentes)
        System.out.println("Test de recherche sur tableau trié de taille " + N);
        for (int k = 0; k < 10; k++) {
            int val = r.nextInt(20000);
            int resS = ChercheSimple(tab, val, 0, N - 1);
            int resDR = ChercheDichoRecWrapper(tab, val, 0, N - 1);
            int resDI = ChercheDichoIt(tab, val, 0, N - 1);
            System.out.printf("val=%d | simple: idx=%d comps=%d | dichoRec: idx=%d comps=%d | dichoIt: idx=%d comps=%d%n",
                    val, resS, compSimple, resDR, compDichoRec, resDI, compDichoIt);
        }
    }
}
