import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;
import java.sql.Date;
public class FinanceTracker
{
    private static final int MAX_TRANSACTIONS = 100;

    private Transaction[] transactions;
    private int transactionCount;
    private double balance;
    public FinanceTracker()
    {
        transactions = new Transaction[MAX_TRANSACTIONS];
        transactionCount = 0;
        balance = 0.0;
    }

    public void addIncome(String description, double amount, String category, String date, String account)
    {
        if (transactionCount >= MAX_TRANSACTIONS)
        {
            System.out.println("Cannot add more transactions. Limit reached.");
            return;
        }
        int id = transactionCount + 1;
        Transaction income = new Income(id, description, amount, category, date, account);
        transactions[transactionCount] = income;
        transactionCount++;
        balance += amount;
        System.out.println("Income added successfully.");
    }

    public void addExpense(String description, double amount, String category, String date, String account)
    {
        if (transactionCount >= MAX_TRANSACTIONS)
        {
            System.out.println("Cannot add more transactions. Limit reached.");
            return;
        }
        int id = transactionCount + 1;
        Transaction expense = new Expense(id, description, amount, category, date, account);
        transactions[transactionCount] = expense;
        transactionCount++;
        balance -= amount;
        System.out.println("Expense added successfully.");
    }

    public void showAllTransactions()
    {
        if (transactionCount == 0)
        {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.println("===== All Transactions =====");
        for (int i = 0; i < transactionCount; i++)
        {
            System.out.println(transactions[i].toString());
        }
        System.out.println();
    }

    public void showBalance()
    {
        System.out.println("Current total balance (all accounts): " + balance );
    }

    public void showSummaryByCategory()
    {
        if (transactionCount == 0)
        {
            System.out.println("No transactions yet.");
            return;
        }

        String[] categories = new String[transactionCount];
        int categoryCount = 0;

        for (int i = 0; i < transactionCount; i++)
        {
            String cat = transactions[i].getCategory();
            boolean exists = false;
            for (int j = 0; j < categoryCount; j++)
            {
                if (categories[j].equalsIgnoreCase(cat))
                {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                categories[categoryCount] = cat;
                categoryCount++;
            }
        }

        System.out.println("===== Summary by Category =====");
        for (int i = 0; i < categoryCount; i++) {
            String cat = categories[i];
            double incomeSum = 0;
            double expenseSum = 0;

            for (int j = 0; j < transactionCount; j++) {
                Transaction t = transactions[j];
                if (t.getCategory().equalsIgnoreCase(cat)) {
                    if (t.getType().equals("INCOME")) {
                        incomeSum += t.getAmount();
                    } else if (t.getType().equals("EXPENSE")) {
                        expenseSum += t.getAmount();
                    }
                }
            }

            System.out.println("Category: " + cat);
            System.out.println("  Total income:  " + incomeSum);
            System.out.println("  Total expenses:" + expenseSum);
            System.out.println("  Net:           " + (incomeSum - expenseSum));
        }
        System.out.println();
    }

    public void showBalanceByAccount()
    {
        if (transactionCount == 0)
        {
            System.out.println("No transactions yet.");
            return;
        }

        String[] accounts = new String[transactionCount];
        int accountCount = 0;

        for (int i = 0; i < transactionCount; i++)
        {
            String acc = transactions[i].getAccount();
            boolean exists = false;
            for (int j = 0; j < accountCount; j++)
            {
                if (accounts[j].equalsIgnoreCase(acc))
                {
                    exists = true;
                    break;
                }
            }
            if (!exists)
            {
                accounts[accountCount] = acc;
                accountCount++;
            }
        }

        System.out.println("===== Balance by Account =====");
        for (int i = 0; i < accountCount; i++)
        {
            String acc = accounts[i];
            double accBalance = 0;

            for (int j = 0; j < transactionCount; j++)
            {
                Transaction t = transactions[j];
                if (t.getAccount().equalsIgnoreCase(acc))
                {
                    if (t.getType().equals("INCOME"))
                    {
                        accBalance += t.getAmount();
                    } else if (t.getType().equals("EXPENSE"))
                    {
                        accBalance -= t.getAmount();
                    }
                }
            }

            System.out.println("Account: " + acc + " | Balance: " + accBalance);
        }
        System.out.println();
    }

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        FinanceTracker tracker = new FinanceTracker();

        int choice;
        do {
            System.out.println("===== Finance Tracker Menu =====");
            System.out.println("1. Add income");
            System.out.println("2. Add expense");
            System.out.println("3. Show all transactions");
            System.out.println("4. Show total balance");
            System.out.println("5. Show summary by category");
            System.out.println("6. Show balance by account");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");

            while (!in.hasNextInt())
            {
                System.out.println("Please enter a number.");
                in.next();
            }
            choice = in.nextInt();
            in.nextLine();
            switch (choice)
            {
                case 1:
                    System.out.print("Description: ");
                    String inDesc = in.nextLine();
                    System.out.print("Amount: ");
                    double inAmount = in.nextDouble();
                    in.nextLine();
                    System.out.print("Category (e.g. Salary, Gift): ");
                    String inCat = in.nextLine();
                    System.out.print("Date (e.g. 2025-12-02): ");
                    String inDate = in.nextLine();
                    System.out.print("Account (e.g. Cash, Kaspi, Halyk): ");
                    String inAccount = in.nextLine();

                    tracker.addIncome(inDesc, inAmount, inCat, inDate, inAccount);
                    break;

                case 2:
                    System.out.print("Description: ");
                    String exDesc = in.nextLine();
                    System.out.print("Amount: ");
                    double exAmount = in.nextDouble();
                    in.nextLine();
                    System.out.print("Category (e.g. Food, Transport): ");
                    String exCat = in.nextLine();
                    System.out.print("Date (e.g. 2025-12-02): ");
                    String exDate = in.nextLine();
                    System.out.print("Account (e.g. Cash, Kaspi, Halyk): ");
                    String exAccount = in.nextLine();

                    tracker.addExpense(exDesc, exAmount, exCat, exDate, exAccount);
                    break;

                case 3:
                    tracker.showAllTransactions();
                    break;

                case 4:
                    tracker.showBalance();
                    break;

                case 5:
                    tracker.showSummaryByCategory();
                    break;

                case 6:
                    tracker.showBalanceByAccount();
                    break;

                case 0:
                    System.out.println("Exiting... Bye!");
                    break;

                default:
                    System.out.println("Unknown option. Please try again.");
                    break;
            }
        } while (choice != 0);

        in.close();
    }
}
