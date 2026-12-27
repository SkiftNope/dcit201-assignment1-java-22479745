// Name: Ralph Caesar Johnson Jnr.
// Student ID: 22479745
// Question 1: Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah",
                "0241234567",
                "1234"
        );

        MoMoWallet wallet2 = new MoMoWallet(
                "Kojo Boateng",
                "0209876543",
                "5678"
        );

        System.out.println("Valid deposit: "
                + wallet1.deposit(7000));

        System.out.println("Invalid deposit: "
                + wallet1.deposit(-100));

        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "0000"));

        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(1000, "1234"));

        System.out.println("Transfer: "
                + wallet1.transfer(wallet2, 500, "1234"));

        System.out.println("Insufficient balance: "
                + wallet1.withdraw(6000, "1234"));

        System.out.println("Daily limit exceeded: "
                + wallet1.withdraw(4000, "1234"));

        System.out.println("PIN changed: "
                + wallet1.changePin("1234", "4321"));

        try {
            new MoMoWallet("Invalid", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: "
                    + e.getMessage());
        }

        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}