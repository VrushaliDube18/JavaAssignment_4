interface Parent1
{
public abstract void getProperty();
}


interface Parent2
{
public abstract void getProperty();
}


class Child implements Parent1,Parent2
{
public void printc()
{
System.out.println("In Child");
}
public void getProperty()
{
System.out.println("Got property of Parent1 and Parent2 ");
}
}


class Daughter implements Parent1,Parent2
{
public void printd()
{
System.out.println("In Daughter");
}
public void getProperty()
{
System.out.println("Got property of Parent1 and Parent2 ");
}
}

 class Child1 extends Child
{
public void display()
{
System.out.println("In Child1");
}
}

 class Child2 extends Child
{
public void printing()
{
System.out.println("In Child2");
}
}


public class Property
{
public static void main(String args [])
{
Child c = new Child();
c.printc();
c.getProperty();

Daughter d = new Daughter();
d.printd();
d.getProperty();


Child1 c1 = new Child1();
c1.display();
c1.getProperty();


Child2 c2 = new Child2();
c2.printing();
c2.getProperty();
}
}