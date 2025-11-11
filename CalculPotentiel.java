
public class CalculPotentiel {
    public static int prodR(int n) {
        n = Math.abs(n);
        if (n < 10) return n;
        return (n % 10) * prodR(n / 10);
    }
    public static int prodI(int n) {
        n = Math.abs(n);
        if (n < 10) return n;
        int prod = 1;
        while (n > 0) {
            prod *= (n % 10);
            n /= 10;
        }
        return prod;
    }

    public static int potR(int n) {
        n = Math.abs(n);
        if (n >= 0 && n <= 9) return 1;
        return 1 + potR(prodR(n));
    }

    public static int potI(int n) {
        n = Math.abs(n);
        int cnt = 1;
        while (n > 9) {
            n = prodI(n);
            cnt++;
        }
        return cnt;
    }

    // max potentiel dans [0..n]
    public static int maxPot(int n) {
        int max = 0;
        for (int i = 0; i <= n; i++) {
            int p = potI(i);
            if (p > max) max = p;
        }
        return max;
    }

    // affiche les nombres <1000 (au sens large) qui ont le plus fort potentiel
    public static void main(String[] args) {
        System.out.println("Exemples : prodR(77)=" + prodR(77) + " potR(77)=" + potR(77));
        int limit = 999;
        int max = 0;
        for (int i = 0; i <= limit; i++) {
            int p = potI(i);
            if (p > max) max = p;
        }
        System.out.println("Potentiel maximal pour n<=999 : " + max);
        System.out.print("Nombres <=999 avec ce potentiel : ");
        for (int i = 0; i <= limit; i++) {
            if (potI(i) == max) System.out.print(i + " ");
        }
        System.out.println();
    }
}
