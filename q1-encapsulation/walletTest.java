
/*
Name: Doku Terhoe Angelina
Student ID: 22446741
Question 1: Testing MoMoWallet
*/

public class WalletTest {

    public static void main(String[] args) {

        // Create two MoMo wallets
        MoMoWallet wallet1 = new MoMoWallet(
                "Angelina", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "Mary", "0551234567", "5678");

        // Display initial wallet details
        System.out.println("INITIAL WALLET DETAILS");
        System.out.println(wallet1);
        System.out.println(wallet2);

        // Test deposit
        System.out.println("\nDEPOSIT TEST");
        System.out.println("Deposit successful: "
                + wallet1.deposit(3000));

        // Test withdrawal
        System.out.println("\nWITHDRAWAL TEST");
        System.out.println("Withdrawal successful: "
                + wallet1.withdraw(500, "1234"));

        // Test incorrect PIN
        System.out.println("\nINCORRECT PIN TEST");
        System.out.println("Withdrawal successful: "
                + wallet1.withdraw(200, "0000"));

        // Test transfer
        System.out.println("\nTRANSFER TEST");
        System.out.println("Transfer successful: "
                + wallet1.transfer(wallet2, 1000, "1234"));

        // Test change PIN
        System.out.println("\nCHANGE PIN TEST");
        System.out.println("PIN changed: "
                + wallet1.changePin("1234", "4321"));

        // Display final wallet details
        System.out.println("\nFINAL WALLET DETAILS");
        System.out.println(wallet1);
        System.out.println(wallet2);

        // Display transaction counts
        System.out.println("\nTRANSACTION COUNTS");
        System.out.println("Angelina: "
                + wallet1.getTransactionCount());
        System.out.println("Mary: "
                + wallet2.getTransactionCount());
    }
}
