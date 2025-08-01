package org.example;
class Add
{
    public void sum()
    {
        int a=2500;
        int b=4580;
        int c=a+b;
        System.out.println("The sum value is:"+c);
    }
}
class sub extends Add {
    public  void subtract()
    {
        int alpha=2500;
        int beta=4580;
        int result=alpha-beta;
        System.out.println("the result"+result);

    }



}

public class inheritance_java {
    public static void main(String[] args) {
        //classname objectname=new classname();
        sub ss=new sub();
        ss.subtract();
        ss.sum();


    }




}
