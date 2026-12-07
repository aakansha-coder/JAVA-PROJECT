import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {
        int atmnumber = 12345;
        int atmpin = 123;

        Scanner sc = new Scanner(System.in);
        ATMOperationInterface op = new ATMOperationImpl();
        IO.print("Enter ATM Number:");

        int atmNumber = sc.nextInt();
        IO.print("Enter Pin: ");
        int pin =  sc.nextInt();
        if((atmnumber==atmNumber) && (atmpin == pin)){
            while(true){
                IO.println("1.View Available Balance\n2.Withdrow Amount\n3.Deposite Amount\n4.View Ministatement\n5.Exit");
                IO.println("Enter Choice: ");
                int ch=sc.nextInt();
                if(ch==1){
                    op.viewBalance();

                }
                else if(ch==2){

                }
                else if(ch==3){

                }
                else if(ch==4){

                }
                else if(ch==5){
                    IO.println("Collect your ATM Card\n Thank you for");
                   
                }
                else{
                    IO.println("Please enter correct choice");
                }
            }
        }
        else{
            IO.println("Incorrect ATM Number or pin");
            
        }
    }
}
