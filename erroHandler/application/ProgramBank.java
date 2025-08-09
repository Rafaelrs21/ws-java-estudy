package erroHandler.application;

import java.util.Scanner;

import erroHandler.entitie.Account;
import erroHandler.exception.BusinessException;

public class ProgramBank {
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            System.out.println("Enter account data: ");
            System.out.print("Number: ");
			int number = sc.nextInt();
			System.out.print("Holder: ");
            sc.nextLine();
			String holder = sc.nextLine();
			System.out.print("Initial balance: ");
			Double balance = sc.nextDouble();
            System.out.print("withdrawLimit: ");
			Double withdraw = sc.nextDouble();

            Account account = new Account(number, holder, balance, withdraw);

            System.out.print("Enter amount for withdraw:");
            Double newWithdraw = sc.nextDouble();
            account.withdraw(newWithdraw);

            try {
                account.withdraw(newWithdraw);
                System.out.printf("Novo saldo: %.2f%n", account.getBalance());
            }
            catch (BusinessException e) {
                System.out.println(e.getMessage());
            }

            sc.close();
    }
}
