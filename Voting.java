import java.util.*;
class Voting{
    public Voting(){
        System.out.println("Welcome to voting");

       
    }
    public static void main(String[] args){
        Voting a=new Voting();
         Scanner sn=new Scanner(System.in);
        System.out.println("Enter your age");
        int age=sn.nextInt();


        if(age>18)
        {
            System.out.println("eligiable for voting");
        }
        else
        {
            System.out.println("Not eligiable for voting");
        }
    }
}