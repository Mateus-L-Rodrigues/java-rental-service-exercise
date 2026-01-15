package Application;

import Entities.Account;
import Entities.BusinessAccount;
import Entities.SavingsAccount;

public class Program {
    public static void main(String[]args){

        Account acc = new Account(1001,"Alex", 0.0);
        BusinessAccount bacc = new BusinessAccount(1002, "Maria", 0.0, 500.0);

        //UPCASTING
        Account acc1 = bacc;
        Account acc2 = new BusinessAccount(1003, "bob", 0.0, 200.0);
        Account acc03 = new SavingsAccount(1004, "Anna", 0.0, 0.01);

        //DOWNCASTING
        BusinessAccount acc4 = (BusinessAccount)acc2;
        acc4.loan(100.0);


        //BusinessAccount acc5 = (BusinessAccount) acc03;
        if(acc03 instanceof BusinessAccount){
            BusinessAccount acc5 = (BusinessAccount) acc03;
            System.out.println("Loan !");
        }
        if (acc03 instanceof SavingsAccount){
            SavingsAccount acc5 = (SavingsAccount) acc03;
            acc5.updateBalance();
            System.out.println("update!  ");
        }

    }
}
