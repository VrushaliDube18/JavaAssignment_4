class Shape 
{
public void area()
{
System.out.println("The Area OF Shape");
}
}
public class Square extends Shape
{
public void area()
{
super.area();
System.out.println("The Area OF Triangle");
}
public static void main(String args[])
{
Square s = new Square();
s.area();
}
}