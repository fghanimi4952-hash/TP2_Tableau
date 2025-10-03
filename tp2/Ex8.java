package tp2;

import java.util.HashSet;

public class Ex8 {
    public static void main(String[] args) {
        int[] t = {1, 3, 3, 5};
        int n = 5;
        HashSet<Integer> set = new HashSet<>();
        for (int val : t) set.add(val);

        System.out.print("Manquants : ");
        for (int i = 1; i <= n; i++)
            if (!set.contains(i)) System.out.print(i + " ");
    }
}

