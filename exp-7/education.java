class college
{
void main()
{
System.out.println("college name is SRGEC:"+college);
}
}
class department extends college
{
void show()
{
System.out.println("Department name is IT:"+department);
}
}
class student extends department
{
void display()
{
System.out.println("student name is yash:"+student);
}
}
public class Education
{
public static void main(String[]args)
college c=new college();
department d=new department();
student s=new student();
c.main()
d.show()
s.display()
}
}