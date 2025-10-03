package tp2;

import java.util.HashMap;

public class Ex7 {
    public static void main(String[] args) {
        int[] t = {3, 3, 4, 2, 3, 3, 5};
        int n = t.length;
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int val : t) freq.put(val, freq.getOrDefault(val, 0) + 1);

        int res = -1;
        for (int key : freq.keySet())
            if (freq.get(key) > n / 2) res = key;

        System.out.println("Majoritaire = " + res);
    }
}
