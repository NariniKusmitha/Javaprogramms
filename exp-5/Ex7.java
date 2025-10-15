class Ex7
{
static public void main(String...args)
{
int a=10;
try
{
if(a<100)
throw new ArrayIndexOutOfBoundsException("a is lessthan 100");
else
System.out.println(a);
}
catch(ArrayIndexOutOfBoundsException e)
{
System.out.println("Wrong input:"+e);
}
}
}