import java.util.Scanner;
// creating abstract class which will act like base class
abstract class Animal{
    abstract void walk ();// we are using semicolon because we will not be using the 
    //walk method in this class 
    // we also donot make object for abstract class because they are like 
    // concepts which can be use by other class but have no self presence
    public void eat(){
}
Animal(){
    System.out.println("creatin new animal");
}
}

class Horse extends Animal{
    public void walk(){
        System.out.println("walk on four legs");
    }
    
    Horse(){
        System.out.println("creating new horse");
    }
}

class Chicken extends Animal{
public void walk(){
    System.out.println("walk on two legs ");
    
}
}

public class OOPS{
    public static void main(String []args){
        Horse h1=new Horse();
    }
}
