import java.util.Scanner;

class Secure_ATM {
    private ATM_Card card;
    private ATM_Transaction transaction;

    public Secure_ATM(ATM_Card card, ATM_Transaction transaction) {
        this.card = card;
        this.transaction = transaction;
    }

    public void accessATM() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter PIN: ");
        String enteredPin = scanner.nextLine();

        if (card.verifyPin(enteredPin)) {
            System.out.println("Access Granted to " + card.cardType());
            card.displayBalance();

            boolean running = true;
            while (running) {
                System.out.println("\nChoose an option:");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Exit");
                System.out.print("Your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter deposit amount: ");
                        double depositAmount = scanner.nextDouble();
                        transaction.deposit(depositAmount, card);
                        break;
                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmount = scanner.nextDouble();
                        transaction.withdraw(withdrawAmount, card);
                        break;
                    case 3:
                        card.displayBalance();
                        break;
                    case 4:
                        running = false;
                        System.out.println("Thank you for using the ATM!");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
        } else {
            System.out.println("Access Denied. Invalid PIN.");
        }
        scanner.close();   // added to close resource
    }
}