package collage.stack;

import java.util.PriorityQueue;

public class PriorityQueueMergeArray {
    public static void main(String[] arg){
        int[] ropes = {4,3,2,6};

        PriorityQueue<Integer> pd = new PriorityQueue<>();
        for(int r : ropes)
            pd.add(r);

        int cost=0;
        while(pd.size()>1){
            int first = pd.poll();
            int se = pd.poll();
            int sum=first+se;

            cost+=sum;
            pd.add(sum);
        }
        System.out.println(cost);
    }
}
