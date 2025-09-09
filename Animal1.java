class Bank_Account 
{
public void getDetails()
{
System.out.ptintln("Personal Details:");
}
public abstract void deposit();
public abstract void withdrawl();
public abstract void checkBalance();
}


class Saving_Account extends Bank_Account
{
public void deposit()
{
System.out.ptintln(" Rs.10000 Deposited in Saving ");
} 
public void withdrawl()
{
System.out.ptintln(" Rs.9000 withdrawed from Saving ");
} 
public void checkBalance()
{
System.out.ptintln(" Balance of Saving");
} 
}


class Current_Account extends Bank_Account
{
public void deposit()
{
System.out.ptintln(" Rs.60000 Deposited in Current ");
} 
public void withdrawl()
{
System.out.ptintln(" Rs.5000 withdrawed from Current ");
} 
public void checkBalance()
{
System.out.ptintln(" Balance of Current");
} 
}

public class Abstract 
{
public static void main(String args[])
{
Bank_Account b1 = new Saving_Account();
Bank_Account b2 = new Current_Account();

b1.getDetail();
b1.deposit();
b1.withdrawl();
b1.checkBalance();

b2.getDetail();
b2.deposit();
b2.withdrawl();
b2.checkBalance();
}
}




