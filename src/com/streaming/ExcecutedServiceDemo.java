import java.util.*;

public class ExcecutorDemo{
    public static void main(String[] args){
        ExcecutorService excecutor = Excecutor.newFixedThreadPool(2);
        excecutor.submit()->System.out.println("Task 1 is running");
         excecutor.submit()->System.out.println("Task 2 is running");
         excecutor.shutdown();
    }
}