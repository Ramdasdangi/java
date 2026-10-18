//  This is program for calculate minimum gift in organization according to rank of employee.
//  condition : Employees having higher ranking get a greater number of gifts than their neighbours.
//  and at least one gift to each employee

import java.util.Scanner;

public class minimumGifts {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter number test case: ");
        int t = sc.nextInt();
        while (t>0){
            System.out.print("Enter number of employee: ");
            int n=sc.nextInt();
            int[] rank = new int[n];
            for (int i = 0; i < n; i++) {
                System.out.print("enter rank of "+i+"th employee : ");
                rank[i]=sc.nextInt();
            }
            int[] gifts = new int[n];
            gifts[0]=1;
            // left to right
            for (int i = 1; i < n; i++) {
                if(rank[i-1] < rank[i]){
                    gifts[i] = gifts[i-1]+1;
                }
                else{
                    gifts[i]=1;
                }
            }

//          right to left
            for (int i = n-2; i <=0 ; i--) {
                if (rank[i] > rank[i+1] && gifts[i] <= gifts[i+1]){
                    gifts[i] = gifts[i+1]+1;
                }
            }
            long ans=0;
            for (int gift : gifts)
                ans +=gift;

            System.out.println("Total minimum gifts required is : "+ans);
            
            t--;
        }

    }
}
