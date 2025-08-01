package org.example;
class tree1{
    public  void leaves1I(){
        System.out.println("leaves based on tree");

    }
}
class leaves1 extends tree1 {
    public void root1(){
        System.out.println("root based on tree");
    }
}
public class hierchicaljava1 {
    public static void main(String[] args) {
       leaves1 ll=new leaves1();
       ll.root1();
       ll.leaves1I();
    }
}
