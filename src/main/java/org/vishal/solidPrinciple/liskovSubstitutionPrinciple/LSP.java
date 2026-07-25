package org.vishal.solidPrinciple.liskovSubstitutionPrinciple;


import java.util.ArrayList;
import java.util.List;

interface DepositOnlyAccount {
    void deposit(double amount);
}

interface WithDrawableAccount extends DepositOnlyAccount {
    void withdraw(double amount);
}

class SavingAccount implements WithDrawableAccount {
    private double balance;

    public SavingAccount(double initialBalance) {
        System.out.println("InitialBalance Saving: " + initialBalance);
        this.balance = initialBalance;
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
            System.out.println("Balance: " + balance);

        } else {
            System.out.println("Insufficient funds");
        }
    }

    @Override
    public void deposit(double amount) {
        System.out.println("SavingAccount: ");
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

}

class CurrentAccount implements WithDrawableAccount {
    private double balance;

    public CurrentAccount(double initialBalance) {
        System.out.println("InitialBalance Current: " + initialBalance);
        this.balance = initialBalance;
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Insufficient funds");
        }
    }

    @Override
    public void deposit(double amount) {
        System.out.println("CurrentAccount: ");
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

}

class FixedDepositAccount implements DepositOnlyAccount {
    private double balance;

    public FixedDepositAccount(double initialBalance) {
        System.out.println("InitialBalance Fixed: " + initialBalance);
        this.balance = initialBalance;
    }

    @Override
    public void deposit(double amount) {
        System.out.println("FixedDepositAccount: ");
        balance += amount;
        System.out.println("Deposited: " + amount);
        System.out.println("Balance: " + balance);
    }

}

class BankClient{
    List<DepositOnlyAccount> depositOnlyAccountList;
    List<WithDrawableAccount> withDrawableAccountList;

    public BankClient(List<DepositOnlyAccount> depositOnlyAccountList, List<WithDrawableAccount> withDrawableAccountList) {
        this.depositOnlyAccountList = depositOnlyAccountList;
        this.withDrawableAccountList = withDrawableAccountList;
    }
    public void performOperations()
    {
        for(DepositOnlyAccount account: depositOnlyAccountList)
        {
            account.deposit(500);
        }

        for(WithDrawableAccount account: withDrawableAccountList)
        {
            account.deposit(1000);
            account.withdraw(500);
        }
    }


}


public class LSP {
    public static void main(String[] args)
    {
        List<DepositOnlyAccount> depositOnlyAccountList = new ArrayList<>();
        depositOnlyAccountList.add(new FixedDepositAccount(1000));

        List<WithDrawableAccount> withDrawableAccountList = new ArrayList<>();
        withDrawableAccountList.add(new SavingAccount(2000));
        withDrawableAccountList.add(new CurrentAccount(3000));

        BankClient bankClient = new BankClient(depositOnlyAccountList, withDrawableAccountList);

        bankClient.performOperations();



    }
}
