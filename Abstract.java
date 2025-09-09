abstract class Bank_Account 
{
public void getDetails()
{
System.out.println("Personal Details:\n Name:Vrushali Dube \nAddress : Derde Korhale \n Contact : 90218xxxxx");
}
public abstract void deposit();
public abstract void withdrawl();
public abstract void checkBalance();
}


class Saving_Account extends Bank_Account
{
public void deposit()
{
System.out.println(" \nRs.10000 Deposited in Saving ");
} 
public void withdrawl()
{
System.out.println(" \nRs.9000 withdrawed from Saving ");
} 
public void checkBalance()
{
System.out.println(" \nBalance of Saving\n");
} 
}


class Current_Account extends Bank_Account
{
public void deposit()
{
System.out.println(" \nRs.60000 Deposited in Current ");
} 
public void withdrawl()
{
System.out.println("\n Rs.5000 withdrawed from Current ");
} 
public void checkBalance()
{
System.out.println("\n Balance of Current\n");
} 
}

public class Abstract 
{
public static void main(String args[])
{
Bank_Account b1 = new Saving_Account();
Bank_Account b2 = new Current_Account();

b1.getDetails();
b1.deposit();
b1.withdrawl();
b1.checkBalance();

b2.getDetails();
b2.deposit();
b2.withdrawl();
b2.checkBalance();
}
}




