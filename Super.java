class Vrushali
{
public Vrushali(String name)
{
System.out.println("Vrushali Constructor : "+ name);
}
}
public class Super extends Vrushali
{
public Super()
{
super("Rutuja");
System.out.println("Super Constructor");
}
public static void main(String args[])
{
Super s = new Super();
}
}