package Practice;

class Class1{
    int x;
    int y;
    Class1(int x, int y){
        this.x=x;
        this.y=y;
        // System.out.println("Constructor called");

    }



}
class SetData{
    Class1 obj;
    String setData(int x, int y){
        obj = new Class1(x, y);
        return "Data Set";
    }
    Class1 getData(){
        return obj;

    }
}

public class Const{

    public static void main(String[] args) {
        SetData sd = new SetData();
        String msg = sd.setData(10, 20);
        System.out.println(msg);
        Class1 d1  = sd.getData();
        System.out.println(d1.x);
        System.out.println(d1.y);
    }
}
