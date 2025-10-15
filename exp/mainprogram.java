class Employee {
 String name;
 double salary;
 void details()
 {
 System.out.println("name:"+name);
 System.out.println("salary:"+salary);
  }
}
public class mainprogram {
 public static void main(String[]args) {
Employee ram=new Employee();
Employee ramu=new Employee();
ram.name="ramu";
ram.salary=32000;
ramu=ram;
ram.details();
ramu.details();
}
}




