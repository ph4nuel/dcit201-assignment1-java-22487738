/*
 * Name: Phanuel Adote Yannick Akpabie
 * Student ID: 22487738
 * Question 1: Encapsulation (Mobile Money Wallet)
 */
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Ama deposits 8000 (expect true): " + ama.deposit(8000));
        System.out.println("Ama deposits -50 (expect false): " + ama.deposit(-50));
        System.out.println("Ama deposits 0 (expect false): " + ama.deposit(0));

        System.out.println("--- Withdrawals ---");
        System.out.println("Wrong PIN (expect false): " + ama.withdraw(100, "9999"));
        System.out.println("Withdraw 1000 (expect true): " + ama.withdraw(1000, "1234"));
        System.out.println("Withdraw 0 (expect false): " + ama.withdraw(0, "1234"));
        System.out.println("More than balance, 20000 (expect false): " + ama.withdraw(20000, "1234"));

        System.out.println("--- Transfers ---");
        System.out.println("Ama sends Kofi 1500 (expect true): " + ama.transfer(kofi, 1500, "1234"));
        System.out.println("Transfer to null (expect false): " + ama.transfer(null, 100, "1234"));
        System.out.println("Transfer to same wallet (expect false): " + ama.transfer(ama, 100, "1234"));

        // Ama has now used 1000 + 1500 = 2500 of her 5000 limit and has 5500 left.
        // 3000 is less than her balance, so only the daily limit can stop it.
        System.out.println("--- Daily limit ---");
        System.out.println("Withdraw 3000, over limit (expect false): " + ama.withdraw(3000, "1234"));
        System.out.println("Withdraw 2500, exactly at limit (expect true): " + ama.withdraw(2500, "1234"));

        System.out.println("--- PIN change ---");
        System.out.println("Wrong old PIN (expect false): " + kofi.changePin("0000", "5678"));
        System.out.println("New PIN too short (expect false): " + kofi.changePin("4321", "56"));
        System.out.println("Valid change (expect true): " + kofi.changePin("4321", "5678"));
        System.out.println("Old PIN no longer works (expect false): " + kofi.withdraw(100, "4321"));
        System.out.println("New PIN works (expect true): " + kofi.withdraw(100, "5678"));

        System.out.println("--- Invalid wallets ---");
        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Pin", "0201112223", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("--- Final wallets ---");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | Transactions: " + kofi.getTransactionCount());
    }
}

