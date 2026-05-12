class Account{
   private String accountHolder;
   private double balance;
   public String getAccountHolder(){
	return accountHolder;
   }
   public void setAccountHolder(String name){
	accountHolder = name;
   }
   public double getBalance(){
	return balance;
   }
   public void setBalance(double newBalance){
	balance = newBalance;
   }
}
   
class Bank{
   void deposit(Account acc, double amount){
	double currentBalance = acc.getBalance();
	acc.setBalance(currentBalance + amount);
	System.out.println("Deposited "+amount);
   }
   void displayAccountDetails(Account acc){
        System.out.println("Current Balance: "+acc.getBalance());
	System.out.println("-----------------------------------");
   }
}
class BankMain{
    public static void main(String[] args){
	Account myAcc = new Account();
	myAcc.setAccountHolder("Dev");
	myAcc.setBalance(1000.0);

        Bank bank = new Bank();
	bank.displayAccountDetails(myAcc);
        bank.deposit(myAcc, 500.0);
	System.out.println("Updated acc details");
	bank.displayAccountDetails(myAcc);

    }
}