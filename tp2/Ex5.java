package tp2;

import java.util.HashSet;

public class Ex5 {
    public static void main(String[] args) {
        int[] t = {4, 5, 1, 2, 3};
        int n = t.length;
        HashSet<Integer> set = new HashSet<>();

        for (int val : t) set.add(val);

        boolean ok = true;
        for (int i = 1; i <= n; i++) {
            if (!set.contains(i)) ok = false;
        }
        System.out.println(ok ? "Vrai (Permutation circulaire)" : "Faux");
    }
}
