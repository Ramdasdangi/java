package collage.Map;

// this is basic program of Hash . In this program how to iterate the values of hash map

import java.util.HashMap;
import java.util.Map;
//import java.util.*;

public class MapFirstExample {
    public static void main(String[] arg){
        Map<Integer, String> map = new HashMap<Integer, String>();

        map.put(100,"Amit");
        map.put(101,"Aman");
        map.put(102,"Rahul");


        // for traversing first we convert HashMap into set
        for(Map.Entry m:map.entrySet()){ //Elements can traverse in any order
            System.out.println(m.getKey()+" "+m.getValue());
        }
    }
}
