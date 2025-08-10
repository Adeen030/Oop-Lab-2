import java.util.Scanner;
class Account{
    int balance;


    public Account() {
        System.out.println("Constructor with no arguments called ");
        balance = 1000;
    }

    public Account(int balance, String name){
        System.out.println("Constructor with arguments called ");
        this.balance = balance;

        System.out.println("Account created for : " + name);
    }
    
    void withdrawBalance(int bal){
        if(bal > balance){
            System.out.println("This amount exceeds the available amount");
        }
        else{
            System.out.println("Amount withdrawn succesfully Rs : " + bal);
        }
    }

    void depositBalance(int bal){
        System.out.println("Balance depositted succesfully Rs : " + bal);
    }

}




public class GradedTask2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account a1 = new Account();

        System.out.println("Enter the amount you want to withdraw : ");
        int amount = sc.nextInt();
        a1.withdrawBalance(amount);

        System.out.println("Enter the amount you want to deposit : ");
        int depositAmount = sc.nextInt();
        a1.depositBalance(depositAmount);

        Account a2 = new Account(1500,"Adeen");
        System.out.println("Enter the amount you want to withdraw : ");
        amount = sc.nextInt();
        a2.withdrawBalance(amount);

        System.out.println("Enter the amount you want to deposit : ");
        depositAmount = sc.nextInt();
        a2.depositBalance(depositAmount);
    }
}
