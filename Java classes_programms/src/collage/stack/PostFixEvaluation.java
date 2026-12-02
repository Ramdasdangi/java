package collage.stack;


import java.util.Scanner;
import java.util.Stack;

//        task : expression evaluate (postfix evaluation using stack)
public class PostFixEvaluation {
    public static void main(String[] arg){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a expression in postfix");
        String str=sc.nextLine();

        Stack<Integer> stack = new Stack<>();
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if(Character.isDigit(c)){
                stack.push(c-'0');
            }
            else{
                int a=stack.pop();
                int b=stack.pop();

                switch (c){
                    case '+' : stack.push(a+b);
                    break;
                    case '-' : stack.push(a-b);
                    break;
                    case '*' : stack.push(a*b);
                        break;
                    case '/' : stack.push(a/b);
                        break;
                }
            }
        }
        System.out.println(stack.pop());
    }
}
