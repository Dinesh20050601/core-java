package org.example;
class tree{
    public void leaves(){
        System.out.println("leaves from trees");
    }
}
class stem extends tree{
    public void root(){
        System.out.println("root based on tree");

    }
}


public class hierchical{
    public static void main(String[] args) {
      stem ss=new stem();
      ss.root();
      ss.leaves();

    }
}
