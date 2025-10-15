class Person {
void introduce(){
System.out.println("I am person.");
 }
}
class student extends Person{
void study(){
System.out.println("I am studing.");
 }
}
class collegestudent extends student {
void attendlecture(){
System.out.println("I am attending a college lectures in SRGEC");
 }
}
public class MultilevelInheritancePerson {
public static void main(String[]args){
collegestudent cs=new collegestudent();
cs.introduce();
cs.study();
cs.attendlecture();
 }
}