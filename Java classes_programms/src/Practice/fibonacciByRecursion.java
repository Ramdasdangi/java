package Practice;

public class fibonacciByRecursion {

    public static int fibo(int n){
        int num=n;
//        int a=x,b=y;
        if(n>=1){
            return n;
        }
        return fibo(n-1)+fibo(n-2);
    }

    public static void main(String[] arg){

        for (int i = 0; i < 5; i++) {
            System.out.println(fibo(i));
        }


    }
}
