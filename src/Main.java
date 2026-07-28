//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);

        ATM atm=new ATM();

        try
        {
            System.out.print("Enter PIN : ");
            int pin=sc.nextInt();

            atm.verifyPin(pin);

            while(true)
            {
                System.out.println("\n----- ATM MENU -----");

                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Exit");

                System.out.print("Enter Choice : ");

                int choice=sc.nextInt();

                switch(choice)
                {
                    case 1:

                        System.out.print("Enter Amount : ");

                        double dep=sc.nextDouble();

                        atm.deposit(dep);

                        break;

                    case 2:

                        System.out.print("Enter Amount : ");

                        double with=sc.nextDouble();

                        atm.withdraw(with);

                        break;

                    case 3:

                        atm.checkBalance();

                        break;

                    case 4:

                        System.out.println("Thank You");

                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice");
                }
            }
        }

        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}