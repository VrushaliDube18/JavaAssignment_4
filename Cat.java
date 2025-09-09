class Animal
{
String color="Pink";
public void  display()
{
System.out.println("The Color is : "+color);
}
}
public class Cat extends Animal
{
String color= "Black";
public void display()
{
System.out.println("The Color Of Cat Is : "+super.color);
System.out.println("The Color Of Cat Is : "+color);
}
public static void main(String argas[])
{
Cat c = new Cat();
c.display();
}
}