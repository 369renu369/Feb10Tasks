import java.util.*;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String m) {
        super(m);
    }
}

abstract class BankAccount {
    private String accNo;
    private double balance;
    protected ArrayList<String> history = new ArrayList<>();

    public BankAccount(String a, double b) {
        accNo = a;
        balance = (b >= 0) ? b : 0;
    }
    
    public String getAccNo() {
        return accNo;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amt) {
        if (amt > 0) {
            balance += amt;
            history.add("Deposit " + amt + " | Bal: " + balance);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    protected void setBalance(double b) {
        balance = b;
    }

    public abstract void withdraw(double amt) throws InsufficientBalanceException;

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String s : history)
                System.out.println(s);
        }
    }
}

class SavingsAccount extends BankAccount {
    public SavingsAccount(String a, double b) {
        super(a, b);
    }

    public void withdraw(double amt) throws InsufficientBalanceException {
        if (amt <= 0)
            throw new InsufficientBalanceException("Invalid amount");
        if (amt > getBalance())
            throw new InsufficientBalanceException("Insufficient balance");
        setBalance(getBalance() - amt);
        history.add("Withdraw " + amt + " | Bal: " + getBalance());
    }
}

class CurrentAccount extends BankAccount {
    double limit = 5000;

    public CurrentAccount(String a, double b) {
        super(a, b);
    }

    public void withdraw(double amt) throws InsufficientBalanceException {
        if (amt <= 0)
            throw new InsufficientBalanceException("Invalid amount");
        if (getBalance() + limit < amt)
            throw new InsufficientBalanceException("Overdraft limit exceeded");
        setBalance(getBalance() - amt);
        history.add("Withdraw " + amt + " | Bal: " + getBalance());
    }
}

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, BankAccount> map = new HashMap<>();

        while (true) {
            System.out.println("\n1.Savings 2.Current 3.Deposit 4.Withdraw 5.Balance 6.History 7.Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Account No: ");
                    String a1 = sc.next();
                    System.out.print("Balance: ");
                    double b1 = sc.nextDouble();
                    map.put(a1, new SavingsAccount(a1, b1));
                    break;

                case 2:
                    System.out.print("Account No: ");
                    String a2 = sc.next();
                    System.out.print("Balance: ");
                    double b2 = sc.nextDouble();
                    map.put(a2, new CurrentAccount(a2, b2));
                    break;

                case 3:
                    System.out.print("Account No: ");
                    String dAcc = sc.next();
                    System.out.print("Amount: ");
                    double dAmt = sc.nextDouble();
                    if (map.containsKey(dAcc))
                        map.get(dAcc).deposit(dAmt);
                    else
                        System.out.println("Account not found");
                    break;

                case 4:
                    System.out.print("Account No: ");
                    String wAcc = sc.next();
                    System.out.print("Amount: ");
                    double wAmt = sc.nextDouble();
                    if (map.containsKey(wAcc)) {
                        try {
                            map.get(wAcc).withdraw(wAmt);
                        } catch (InsufficientBalanceException e) {
                            System.out.println(e.getMessage());
                        }
                    } else {
                        System.out.println("Account not found");
                    }
                    break;

                case 5:
                    System.out.print("Account No: ");
                    String bAcc = sc.next();
                    if (map.containsKey(bAcc))
                        System.out.println("Balance: " + map.get(bAcc).getBalance());
                    else
                        System.out.println("Account not found");
                    break;

                case 6:
                    System.out.print("Account No: ");
                    String hAcc = sc.next();
                    if (map.containsKey(hAcc))
                        map.get(hAcc).showHistory();
                    else
                        System.out.println("Account not found");
                    break;

                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
