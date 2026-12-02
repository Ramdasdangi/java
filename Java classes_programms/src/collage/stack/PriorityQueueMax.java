package collage.stack;

import java.util.*;


/*
public class PriorityQueueMax {
    public static void main(String[] arg){
        int[] arr={7,10,4,3,20,15};
        int k=3;
        PriorityQueue<Integer> max=new PriorityQueue<>();
        for (int i = 0; i < arr.length ; i++) {
            max.add(arr[i]);
        }
        for (int i = 0; i < k-1; i++) {
            max.poll();
        }
        System.out.println("Kth smallest : "+max.poll());
    }
}
*/

public class PriorityQueueMax {
    public static void main(String[] arg){
        int[] arr={7,10,4,3,20,15};
        int k=3;
        PriorityQueue<Integer> max=new PriorityQueue<>(Collections.reverseOrder());
        for (int num : arr) {
            max.add(num);
            if(max.size()>k)
                max.poll();
        }

        System.out.println("Kth smallest : "+max.peek());
    }
}