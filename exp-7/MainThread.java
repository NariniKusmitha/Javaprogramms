class GoodMoringThread extends Thread
{
public void run()
{
try {
while(true){
System.out.println("Good Moring");
Thread.sleep(1000);
 }
} catch(InterruptedException e) {
System.out.println(e);
  }
 }
}
class HelloThread extends Thread {
public void run(){
try {
while (true){
System.out.println("Hello");
Thread.sleep(2000);
 }
} catch(InterruptedException e){
System.out.println(e);
 }
 }
}
class WelcomeThread extends Thread {
public void run(){
 try {
while(true){
System.out.println("Welcome");
Thread.sleep(3000);
 }
} catch(InterruptedException e) {
System.out.println(e);
   }
  }
}
public class MainThread {
public static void main(String[]args){
GoodMoringThread t1=new GoodMoringThread();
HelloThread t2=new HelloThread();
WelcomeThread t3=new WelcomeThread();
t1.start();
t2.start();
t3.start();
 }
}