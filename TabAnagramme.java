
import java.util.*;

public class TabAnagramme {
    private ArrayList<String> tab;

    public TabAnagramme() {
        tab = new ArrayList<>();
    }

    public ArrayList<String> gettab() {
        return tab;
    }

    private static void swap(char[] a, int i, int j) {
        char t = a[i]; a[i] = a[j]; a[j] = t;
    }

    // génère toutes les anagrammes en permutant à partir d'index 'indice'
    public void anagrammes(char[] mot, int indice) {
        if (indice == mot.length - 1) {
            tab.add(new String(mot));
            return;
        }
        for (int i = indice; i < mot.length; i++) {
            swap(mot, indice, i);
            anagrammes(mot, indice + 1);
            swap(mot, indice, i); // backtrack
        }
    }

    public static void main(String[] args) {
        String s = "abc";
        TabAnagramme ta = new TabAnagramme();
        ta.anagrammes(s.toCharArray(), 0);
        System.out.println("Anagrammes de " + s + " : " + ta.gettab());
    }
}
