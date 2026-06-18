import java.util.*;
public class atmsimulator2 {
   static Scanner sc= new Scanner(System.in);
    public static void checkBalance(double balance){
        System.out.println("current balance = "+ balance);
        return;
    }
    public static double deposit(double balance){
        System.out.println("enter the amount you deposit");
        double amount= sc.nextDouble();
        if(amount<=0){
            System.out.println("not valid ! please try again .");
            return balance;
        }
        balance+=amount;
        System.out.println("deposit amount = "+ amount);
        System.out.println("upadated balance = "+ balance);
        return balance;
    }
    public static double withdraw(double balance){
        System.out.println("enter the amount you want to withdraw :");
        double amount= sc.nextDouble();
        if(amount<=0){
            System.out.println("invalid entry ! try again .");
            return balance;
        }
        if(amount<=balance){
            System.out.println("previous amount = "+ balance);
            balance-=amount;
            System.out.println("withdraw amount = "+ amount);
            System.out.println("updated balance = "+ balance);
        }
        else{
            System.out.println(" insufficient balance ! withdraw failed .");
        }
        return balance;
    }
    public static void main(String args []){
        int correctPin = 1224;
        boolean accessGranted = false;
        for(int i=1; i<=3; i++){
        System.out.println(" Enter PIN : ");
        int pin= sc.nextInt();
        if(pin == correctPin){
            accessGranted = true;
            break;
        }
        else{
            System.out.println("wrong pin !  "+ (3-i)+ "attempt(s) left .");
        }
    }
    if(!accessGranted){
        System.out.println("Card Blocked ! ");
        sc.close();
        return;
    }
        double balance = 8000;
        while(true){
            System.out.println("\n_ _ _ _ ATM SIMULATOR _ _ _ _");
            System.out.println(" 1. check balance");
            System.out.println("2. deposit amount");
            System.out.println("3. withdraw amount");
            System.out.println("4. exit");
            System.out.println("enter your choice : ");
            int choice= sc.nextInt();
            switch(choice){
                case 1: checkBalance(balance);
                break;
                case 2: balance = deposit(balance);
                break;
                case 3: balance = withdraw(balance);
                break;
                case 4: System.out.println(" thank you for visiting .");
                sc.close();
                return;
                default : System.out.println(" invalid choice ! try again .");
            }
        }
    }
}
