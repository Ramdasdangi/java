package collage.Map;

import java.util.HashMap;

public class frequencyOfArrayElement {
    public static void main(String[] arg){
        int[] ar={1,2,2,3,3,3};
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i : ar){
            map.put(i, map.getOrDefault(i,0)+1);
        }
        System.out.println(map);
    }
}
