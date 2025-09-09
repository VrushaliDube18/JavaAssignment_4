class RBI 
{
public int roi()
{
return 10;
}
}
public class SBI extends RBI
{
public int roi()
{
return 14;
}
public static void main(String args[])
{
SBI s = new SBI();
s.roi();
System.out.println("ROI is :"+s.roi());
}
}