
package JavaProgramming;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class AtmOperationImpl implements AtmOperationInterf {
    ATM atm = new ATM();
    private int transactionID = 1;
    //Map<Double,String>ministatement=new HashMap<>();
    LinkedHashMap<Integer, String> ministatement = new LinkedHashMap();

    @Override
    public void viewBalance() {
        System.out.println("Available Balance is : " + atm.getBalance());
        // Logic to display account balance
    }

    @Override
    public void withdrawAmount(double withdrawAmount) {
        // Logic to withdraw money
        if (withdrawAmount <= 0) {
            System.out.println("Invalid withdrawAmount");
        } else if (withdrawAmount % 500 != 0) {
            System.out.println("please enter the amount which is multiple of 500");
        } else if (withdrawAmount <= atm.getBalance()) {
            ministatement.put(transactionID++, ". " + withdrawAmount + " withdrawn");
            System.out.println(" Collect you are cash !!" + withdrawAmount);
            System.out.println("₹" + withdrawAmount + " Cash collected successfully");
            atm.setBalance(atm.getBalance() - withdrawAmount);
            viewBalance();
        } else {
            System.out.println("insufficient Balance !!");
        }
    }


    @Override
    public void depositAmount(double depositAmount) {
        if (depositAmount > 0) {
            ministatement.put(transactionID++, " " + depositAmount + " deposited");
            System.out.println("₹" + depositAmount + " deposited successfully!");
            atm.setBalance(atm.getBalance() + depositAmount);
            viewBalance();
            // Logic to deposit money
        } else {
            System.out.println("Invalid amount");
        }
    }

    public void ViewMiniStatement() {
        System.out.println("========== MINI STATEMENT ==========");
        if (ministatement.isEmpty()) {
            System.out.println("no transaction available");

        } else {// Logic to display mini statement
            for (Map.Entry<Integer, String> m : ministatement.entrySet()) {

                System.out.println("transactionID:" + m.getKey() + "|" + m.getValue());


            }
        }

        System.out.println("====================================");
    }
}






