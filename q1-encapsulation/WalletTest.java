//Name: Bess Edudzi Doe-Dartey
//Index Number: 22482413
//Question Number: 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        // 1. Valid and invalid deposits
        System.out.println("Valid deposit (8000): " + ama.deposit(8000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));
        System.out.println("Invalid deposit (0): " + ama.deposit(0.0));

        // 2. Withdrawal with wrong PIN
        System.out.println("Withdraw wrong PIN: " + ama.withdraw(200.0, "9999"));

        // 3. Successful withdrawal
        System.out.println("Withdraw 500 (valid): " + ama.withdraw(500.0, "1234"));

        // 4. Transfer between wallets (counts toward daily limit: 500 + 1500 = 2000)
        System.out.println("Transfer 1500 Ama -> Kwame: " + ama.transfer(kwame, 1500.0, "1234"));
        System.out.println("Transfer to self (invalid): " + ama.transfer(ama, 100.0, "1234"));
        System.out.println("Transfer to null (invalid): " + ama.transfer(null, 100.0, "1234"));

        // 5. Withdrawal larger than balance
        System.out.println("Withdraw > balance (99999): " + ama.withdraw(99999.0, "1234"));

        // 6. Withdrawal that breaks daily limit (2000 + 3500 = 5500 > 5000.0)
        System.out.println("Withdraw > daily limit (3500): " + ama.withdraw(3500.0, "1234"));

        // 7. PIN change (valid and invalid)
        System.out.println("Change PIN (wrong old): " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN (bad new format): " + ama.changePin("1234", "12a4"));
        System.out.println("Change PIN (valid): " + ama.changePin("1234", "5678"));

        // 8. Invalid phone number caught by constructor
        try {
            new MoMoWallet("Kojo", "1241234567", "1111");
            System.out.println("ERROR: Invalid phone was not caught");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        // 9. Print both wallets at the end
        System.out.println(ama + " | txns: " + ama.getTransactionCount());
        System.out.println(kwame + " | txns: " + kwame.getTransactionCount());
    }
}