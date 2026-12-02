package collage.Map;

import java.util.HashMap;

public class ChangeElementsOFHashMap {
    public static void main(String[] arg){
        HashMap<Integer, String> hm =new HashMap<Integer, String>();
        hm.put(1,"JAva");
        hm.put(2,"is");
        hm.put(3,"Dynamic");

        System.out.println("Initially map "+hm);

        hm.put(3,"PlatForm Independent");
        System.out.println("Updated Mao "+hm);
    }
}
