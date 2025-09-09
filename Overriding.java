class Calculator
{
int a=10;
int b = 12;
public int sum()
{
return a+b;
}
public int diff()
{
return a-b;
}
public int div()
{
return a/b;
}
}
public class Addition extends Calculator
{
public int sum()
{
int a =5;
int b = 4;
return a+b;
}
}
public class Subtraction extends Calculator
{
public int diff()
{
int a =4;
int b = 6;
return a-b;
}
}
public class Division extends Calculator
{
public int div()
{
int a =3;
int b = 9;
return a/b;
}
}
public class Overriding
{
public static void main(String args[]){
Addition t = new Addition();
t.sum();
System.out.println(" "+ t.sum);

Subtraction s = new Subtraction();
s.diff();
System.out.println(" "+s.diff );

Division d= new Division();
d.div();
System.out.println(" "+ d.div);

}
}





