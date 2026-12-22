//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION1: ENCAPSULATION

public class WalletTest {
    public static void main(String[] args){
        // CREATING TWO WALLETS
        MoMoWallet michael = new MoMoWallet("MICHAEL GYAMENA", "0530239786","5670");
        MoMoWallet kofi = new MoMoWallet("KOFI MENSAH", "0598588585", "4645");
        //A VALID DEPOSIT
        System.out.println("Valid Deposit: " + michael.deposit(900));
        //AN INVALID DEPOSIT
        System.out.println("Invalid Deposit: " + michael.deposit(-150));
        //A WITHDRAWAL WITH A WRONG PIN
        System.out.println("Wrong PIN withdrawal: " + michael.withdraw(400 , "0220"));
        //A SUCCESSFUL WITHDRAWAL
        System.out.println("Successful withdrawal: " + michael.withdraw(400 , "5670"));
        //A TRANSFER BETWEEN THE WALLETS
        System.out.println("Transfer from michael to kofi: " + michael.transfer(kofi, 300,"5670" ));
        //A WITHDRAWAL LARGER THAN THE BALANCE
        System.out.println("Withdrawal above balance: " + michael.withdraw(2000 , "5670"));
        //A WITHDRAWAL THAT BREAKS THE DAILY LIMIT
        System.out.println("Withdrawal above daily limit: " + michael.withdraw(5500 , "5670"));
        //A PIN CHANGE
        System.out.println("Change PIN: " + michael.changePin("5670", "1522"));
        //AN INVALID PHONE NUMBER
        try {
            MoMoWallet invalidWallet = new MoMoWallet("Isaac", "243423443243", "3434");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }
        //PRINT BOTH WALLETS
        System.out.println("\n--- FINAL WALLET DETAILS ---");
        System.out.println(michael);
        System.out.println(kofi);
    }
}
