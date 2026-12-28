package Encapsulation;
// name : Eyiram Kofi Ashiagbor
// student id : 22470134
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet Eyiram = new MoMoWallet("Eyiram Ashiagbor", "0537790773", "1234");
        MoMoWallet Elikplim = new MoMoWallet("Elikplim Ashiagbor", "0206511607", "4321");

        System.out.println("Deposits:");
        System.out.println("deposit 1000.00 -> " + Eyiram.deposit(1000.00));
        System.out.println("deposit 0.00 -> " + Eyiram.deposit(0.00));
        System.out.println();   

        System.out.println("Withdrawals:");
        System.out.println("withdraw 200.00 with wrong PIN 0000 -> " +    Eyiram.withdraw(200.00, "0000"));
        System.out.println("withdraw 200.00 with PIN 1234 -> " + Eyiram.withdraw(200.00, "1234"));
        System.out.println("withdraw 50000.00 more than balance -> " + Eyiram.withdraw(50000.00, "1234"));
        System.out.println();

        System.out.println("Daily limit:");
        System.out.println("deposit 10000.00 -> " + Eyiram.deposit(10000.00));
        System.out.println("withdraw 4000.00 -> " + Eyiram.withdraw(4000.00, "1234"));
        System.out.println("withdraw 2000.00 would pass the limit -> " + Eyiram.withdraw(2000.00, "1234"));

        System.out.println("Transfers:");
        System.out.println("transfer to null wallet -> " + Eyiram.transfer(null, 100.00, "1234"));
        System.out.println("transfer to same wallet -> " + Eyiram.transfer(Eyiram,  100.00, "1234"));
        System.out.println("transfer 500.00 to Elikplim -> " + Eyiram.transfer(Elikplim, 500.00, "1234"));
        System.out.println();

        System.out.println("PIN change:");
        System.out.println("changePin with wrong old PIN -> " + Eyiram.changePin("9999", "4567"));
        System.out.println("changePin to 2 digits -> " + Eyiram.changePin("1234", "12"));
        System.out.println("changePin 1234 to 4567 -> " + Eyiram.changePin("1234", "4567"));
        System.out.println("withdraw 100.00 with old PIN 1234 -> " +    Eyiram.withdraw(100.00, "1234"));
        System.out.println("withdraw 200.00 with new PIN 4567 -> " + Eyiram.withdraw(200.00, "4567"));
        System.out.println("withdraw 300.00 transfer already counted -> " + Eyiram.withdraw(300.00, "4567"));
        System.out.println();

        System.out.println("Invalid constructor arguments:");
        try{    
            
            new MoMoWallet("Yaw Owusu", "241234567", "1234");
            System.out.println("no exception thrown for bad phone number");
        }   
        catch(IllegalArgumentException e){
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }   
        try{
            new MoMoWallet("Yaw Owusu", "024111222  3", "12a4");
            System.out.println("no exception thrown for bad PIN");  
        }
        catch(IllegalArgumentException e){
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }   
        System.out.println();

        System.out.println("Wallets at the end:");
        System.out.println("Eyiram: " + Eyiram.getBalance());
        System.out.println("Elikplim: " + Elikplim.getBalance());   
    }
}