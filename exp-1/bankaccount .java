import.java.util.scaner;
public class bank account manger {
  storing accountholder;
  int account number;
   float balance ;
   final float min-balance=100.00;
    bank account manger (string acc hold,int acc number float bal){
    account holder=acc hold;
    account number=acc nu;
     balance=bal;
 }
 public void deposit(float amount){
  balance +=amount;
  System.out.println("deposit $"+amount); 
  }
 public boolean with drawl(float amount){
  if(balance>amount && (balance -amount)>min - balance)
  {
 balance -=amount;
 System.out.println("with draw $" +amount);
}
  else{
 system.out.println("insufficiant founds");
}
}
public void display(){
 System.out.println( ===account summary ===)
 System.out.println(account holder:)
 System.out.println(account name:)
 System.out.println(balance:)
}
 public static void main(string[] args){
 Scanner s=new Scanner(System.in);
 System.out.println("enter account holder name:");
  String acc holder=S.next();
 System.out.println("enter account number:");
  int accno=S.next();
 System.out.println("enter initial deposit $");
  float balance=S.next float();
 bank account manger my account=new bank account manger(acc hold,accno,bal);
 int choice=S.next int();
 boolean running=true;
  while(running) {
 System.out.println("=== banking operatoin=");
 System.out.println("\n 1.deposit \n 2with draw \n 3.display \n 4.exit");
}
 switch(choice)
 case 1:
        System.out.println("enter account:");
        float amount= S.next float();
        deposit (amount);
        break;
 case 2:       
         System.out.println("enter amount:");
         float  amount=S.next float();
          withdrawl(amount);
          break;
 case 3:
         display()
         break;
  case :4
        running=false;
        System.out.println("thank you for using bank account manger:");
        break;
 default:
          System.out.println("enter valid choice:");
          break;