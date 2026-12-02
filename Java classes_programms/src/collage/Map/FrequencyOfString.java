package collage.Map;

import java.util.*;

public class FrequencyOfString {
    public static void main(String[] arg) {
        String st = "javvaa";
        HashMap<Character, Integer> hm = new HashMap<Character, Integer>();

        for (Character c:st.toCharArray()){
            hm.put(c , hm.getOrDefault(c,0)+1);
        }
        System.out.println(hm);

    }
}
