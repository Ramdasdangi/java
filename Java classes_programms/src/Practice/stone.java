package Practice;

import java.util.Scanner;

public class stone {

    //  for gravity
    public static void gravity(char[][] arr){
        int row=arr.length;
        int column=arr[0].length;

        for (int i = 0; i < column; i++) {
            int stoneCount =0;
            for (int j = 0; j < row; j++) {
                if(arr[j][i]=='*')
                    stoneCount++;
            }

            for (int j = 0; j < row; j++) {
                if(arr[j][i] >= row - stoneCount){
                    arr[j][i]='*';
                }
                else{
                    arr[j][i]='.';
                }
            }
        }
    }

    // for rotate right by 90 degree
    public static char[][] rotateRight(char[][] arr){
        int row = arr.length;
        int column = arr[0].length;

        char[][] box = new char[column][row];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                box[j][row - 1 - i] = box[i][j];
            }
        }
        return box;
    }

    // for rotate left by 90 degree
    public static char[][] rotateLeft(char[][] box) {
        int rows = box.length;
        int cols = box[0].length;
        char[][] newBox = new char[cols][rows]; // Dimensions swap!

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                newBox[cols - 1 - j][i] = box[i][j];
            }
        }
        return newBox;
    }


    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter dimantion M X N");
        int m=sc.nextInt();

        int n= sc.nextInt();

        char[][] arr=new char[m][n];
        for (int i = 0; i < m; i++) {
            System.out.println("Input "+i+" line charecters '*' or '.'");
            for (int j = 0; j < n; j++) {
                char ch=sc.next().charAt(0);
                arr[i][j]=ch;
            }
        }

//        for (int i = 0; i < row; i++) {
//            for (int j = 0; j < column; j++) {
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }

        gravity(arr);

        System.out.println("enter number of instruction ");
        int k=sc.nextInt();
        for (int i = 0; i < k; i++) {
            String instruct = sc.next();

            if(instruct.equals("right")){
                arr=rotateRight(arr);
            }
            else if(instruct.equals("left")){
                arr=rotateLeft(arr);
            }
            gravity(arr);
        }

        // print final array

        int fRow = arr.length;
        int fColumn = arr[0].length;
        for (int i = 0; i < fRow; i++) {
            for (int j = 0; j < fColumn; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
