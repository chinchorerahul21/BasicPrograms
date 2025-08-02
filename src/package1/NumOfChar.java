package BasiProgramsPractice;

import java.util.HashMap;
import java.util.Map;

public class NumOfChar {
    public static void main(String[] args) {
        String s = "abcabcbdbsab";
        Map<Character, Integer> hm = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(hm.containsKey(c)) {
                int val = hm.get(c);
                hm.replace(c, val + 1);
            } else {
                hm.put(c, 1);
            }
        }
        for ( char c : hm.keySet()) {
            System.out.println(c +":" + hm.get(c));
        }

    }
}
