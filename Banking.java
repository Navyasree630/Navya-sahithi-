import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the name:");
        String name=sc.nextLine();
        System.out.println("enter the age:");
        int age=sc.nextInt();
        System.out.println("enter the gender");
        String gender=sc.next();
        System.out.println("enter the number");
        int number=sc.nextInt();
        System.out.println("Enter account balance :");
        int balance=sc.nextInt();
         System.out.println("Do u have intrest to take loan ?");
         System.out.println("1.Yes");
         System.out.println("2.N0");
         System.out.println("Choose an option : ");
         int option=sc.nextInt();
         switch(option){
             case 1:
                 System.out.println("How much do u want ?");
                 double amount=sc.nextDouble();
                 System.out.println("Enter number of years ?");
                 int year=sc.nextInt();
                 double intrest=(amount*year*9.1)/100;
                 System.out.println("Intrest :"+intrest);
                 break;
            case 2:
                System.out.println("....Thank you...");
                break;
            default:
            System.out.println("Enter valid option :");
         }
         System.out.println("Choose an option : ");
         System.out.println("1. Withdraw");
         System.out.println("2. Deposit");
         System.out.println("Enter ur choice(1-2) :");
         int ch=sc.nextInt();
         switch(ch){
             case 1:
                 System.out.println("Enter the amount to withdraw");
                 int wamount=sc.nextInt();
                 System.out.println("Transaction Succesfull...");
                 int currentbal;
                 currentbal=balance-wamount;
                 System.out.println("Current balance :"+currentbal);
                 break;
            case 2:
                System.out.println("Enter the amount to deposit :");
                int damount=sc.nextInt();
                System.out.println("Transaction Succesfull...");
                currentbal=balance+damount;
                System.out.println("Current balance :"+currentbal);
                break;
}
}
                   }
