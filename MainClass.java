package JavaProgramming;
import java.util.InputMismatchException;
import java.util.Scanner;
public class MainClass {
    public static void main(String args[]) {
        AtmOperationInterf op = new AtmOperationImpl();
        int atmNumber = 12345;
        int atmPin = 123;
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome TO ATM Machine!!!");



            boolean isAuthenticated = false;

            for (int attempt = 1; attempt <= 3; attempt++) {
                System.out.println("Enter atmNumber : ");
                int atm = sc.nextInt();
                System.out.println("Enter atmPin : ");
                int pin = sc.nextInt();



                if (atmNumber == atm && atmPin == pin) {

                    System.out.println("Login Successful!");
                    isAuthenticated = true;
                    break;

                } else {

                    System.out.println("Incorrect ATM number or PIN!");

                    if (attempt < 3) {
                        System.out.println("Attempts remaining: " + (3 - attempt));
                    }
                }
            }

            if (!isAuthenticated) {

                System.out.println("You have entered incorrect details 3 times.");
                System.out.println("Your ATM session has been blocked.");
                System.out.println("Thank you for using ATM Machine!");

                sc.close();
                return;
            }

// Keep your existing while(true) ATM menu here.

            while(true) {
                System.out.println("1.View Available Balance\n2.Withdraw Amount\n3.Deposit Amount\n4. View Minitatement\n5. Exit");
                System.out.println("Enter the choice");
                int ch;
                try{
                    ch=sc.nextInt();
                }
                catch(InputMismatchException e){
                    System.out.println("Invalid input! Please enter a number ");
                    sc.next();
                    continue;



                }

                if(ch==1){
                    op.viewBalance();

                }
                else if(ch==2){
                    System.out.println("Enter Amount to withdraw :");
                    double withdrawAmount = sc.nextDouble();
                    op.withdrawAmount(withdrawAmount);

                }
                else if (ch==3){
                    System.out.println("Enter Amount to deposit :");
                    double depositAmount = sc.nextDouble();
                    op.depositAmount(depositAmount);

                }
                else if(ch==4){
                    op.ViewMiniStatement();

                }
                else if(ch==5){
                    System.out.println("Collect your are ATM card\n Thank you for using ATM Machine");
                    System.exit(0);
                }
                else{
                    System.out.println("Please enter the correct choice");

                }

            }
        }


        }



