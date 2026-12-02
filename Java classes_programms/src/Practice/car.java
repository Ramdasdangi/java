package Practice;

import com.sun.tools.javac.Main;

public class car {
    static void fullThrottle(){
        System.out.println("the car is going as fast as it can!");
    }
    public static void speed(int maxSpeed){
        System.out.println("speed of car is "+maxSpeed);
    }

    public static void main(String[] arg){
//        car myCar = new car();
//        myCar.fullThrottle();
//        fullThrottle();
//        myCar.speed(200);
        speed(200);

    }
}
