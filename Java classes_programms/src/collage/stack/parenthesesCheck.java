package collage.stack;

import java.util.Iterator;
import java.util.Scanner;
import java.util.Stack;

public class parenthesesCheck {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter expression: ");
        String str = sc.nextLine();

        Stack<Character> stack = new Stack<Character>();
        boolean balanced = true;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            if(c=='(' || c=='{' || c=='['){
                stack.push(c);
            }
            if(c==')' || c=='}' || c=='['){
                if(stack.empty()){
                    balanced =false;
                    break;
                }
                char top = stack.peek();
                if(c==')' && top=='(' ||
                        c==']' && top == '[' ||
                        c=='}' && top == '{'){
                    stack.pop();
                }else{
                    balanced=false;
                    break;
                }
            }
        }

        if(!stack.empty())
            balanced=false;
        if(balanced)
            System.out.println("balanced");
        else
            System.out.println("unbalanced");

    }
}
