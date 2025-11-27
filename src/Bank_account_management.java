import java.util.Scanner;

class bankaccount {

    //encapsulation private data members
    private String accountholder;
    private long accountnumber;
    private double balance;

    //constructors
    public bankaccount(String accountholder, long accountnumber, double balance) {
        this.accountholder = accountholder;
        this.accountnumber = accountnumber;
        this.balance = balance;
    }

    //getter methods
    public String getaccountholder() {
        return accountholder;
    }

    public long getaccountnumber() {
        return accountnumber;
    }

    public double getBalance() {
        return balance;
    }

    //setter method

    public void setaccountholder(String accountholder) {
        this.accountholder = accountholder;
    }

    //deposite method

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("deposited: " + amount);
            System.out.println("new balance: " +balance);
        } else {
            System.out.println("invalid deposited amount");
        }
    }

    //withdraw method

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("money withdraw : " + amount);
            System.out.println("new balance: " +balance);
        } else {
            System.out.println("insufficient balance");
        }
    }

    //display details

    public void display(){
        System.out.println("account holder : " + accountholder);
        System.out.println("account number : " + accountnumber);
        System.out.println("balance : " +balance);
        System.out.println("-------------------------------------");
    }
}

//main class
public class Bank_account_management{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("enter your name: ");
        String name = sc.nextLine();

        System.out.print("enter your account number: ");
        Long accountnumber = sc.nextLong();

        System.out.print("enter your current balance: ");
        Double balance = sc.nextDouble();


        //creating objects
        bankaccount acc1 = new bankaccount(name, accountnumber, balance);

        acc1.display();

        //asking if user wnats to deposit or withdraw
        System.out.println("type 'deposit' if you want deposite amount or else type 'withdraw' if you want to withdraw amount ");
        sc.nextLine();
        String choice = sc.nextLine();

        if(choice.equalsIgnoreCase("deposit")){
            System.out.println("enter amount to deposite: ");
//            Scanner sc = new Scanner(System.in);
            double amount = sc.nextDouble();
            acc1.deposit(amount);
        }
        else{
            System.out.println("enter amount to withdraw: ");
//            Scanner sc = new Scanner(System.in);
            double amount = sc.nextDouble();
            acc1.withdraw(amount);
        }


    }
}
