class Box {
double width;
double height;
double depth;
Box(double w,double h,double d){
width=w;
height=h;
depth=d;
}
double volume(){
return width*height*depth;
}
}
public class BoxDemo7{
public static void main(String args[]){
Box mybox1=new(10,20,15);
Box mybox2=new(3,6,9);
Box mybox3=new();
double vol;
vol=mybox1.volume();
System.out.println("volume is"+vol);
vol=mybox2.volume();
System.out.println("volume is"+vol);
}
}
