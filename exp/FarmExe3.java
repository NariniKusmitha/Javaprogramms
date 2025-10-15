class Farm  {
private double length;
private double width;
public double area() {
      return length*width;
}
public void setSides(double  l,double w) {
  length =l;
  width =w;
 }
public double getlength() {
    return length;
}
public double getwidth() {
     return width;
}
}
public class FarmExe3 {
public static void main(String args[]) {
       Farm farm1 =new Farm();
       double farmArea;
       farm1.setSides(50.0,20.0);
       farmArea = farm1.area();
       System.out.println("Area of farm1="+farmArea);
       System.out.println("Area of farm1="+farm1.getlength());
       System.out.println("Area of farm1="+farm1.getwidth());
 }
}