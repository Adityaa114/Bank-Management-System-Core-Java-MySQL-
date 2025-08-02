import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();

        while (true) {
            System.out.println("\n--- Bank System (SQL) ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Show All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            String accNo;
            switch (ch) {
                case 1:
                    System.out.print("Account Number: ");
                    accNo = sc.nextLine();
                    System.out.print("Holder Name: ");
                    String name = sc.nextLine();
                    if (service.createAccount(accNo, name)) {
                        System.out.println("✅ Account created.");
                    }
                    break;

                case 2:
                    System.out.print("Account Number: ");
                    accNo = sc.nextLine();
                    System.out.print("Amount to deposit: ");
                    double dep = sc.nextDouble();
                    if (service.deposit(accNo, dep)) {
                        System.out.println("✅ Deposit successful.");
                    }
                    break;

                case 3:
                    System.out.print("Account Number: ");
                    accNo = sc.nextLine();
                    System.out.print("Amount to withdraw: ");
                    double wd = sc.nextDouble();
                    if (service.withdraw(accNo, wd)) {
                        System.out.println("✅ Withdrawal successful.");
                    } else {
                        System.out.println("❌ Insufficient balance or account not found.");
                    }
                    break;

                case 4:
                    System.out.print("Account Number: ");
                    accNo = sc.nextLine();
                    BankAccount acc = service.getAccount(accNo);
                    if (acc != null) {
                        System.out.println("Holder: " + acc.getHolderName());
                        System.out.println("Balance: ₹" + acc.getBalance());
                    } else {
                        System.out.println("❌ Account not found.");
                    }
                    break;

                case 5:
                    service.showAllAccounts();
                    break;

                case 6:
                    System.out.println("👋 Exiting. Bye!");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid option.");
            }
        }
    }
}