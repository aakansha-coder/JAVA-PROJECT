public class ATM {
    private double balance;
    private double depositeAmount;
    private double withdrowAmount;
    
    //default constructor
    public ATM(){

    }

    //getter setter

public  double getbalance() {
    return balance;
}

  public void setBalance(double balance) {
    this.balance = balance;
  } 

   public double getDepositeAmount() {
    return depositeAmount;
  } 


  public void setDepositeAmount(double depositeAmount) {
    this.depositeAmount = depositeAmount;
  }

  public double getWithdowAmount(){
    return withdrowAmount;
  }

  public void setWithdrowAmount(double withdrowAmount){
    this.withdrowAmount = withdrowAmount;
  }
}
