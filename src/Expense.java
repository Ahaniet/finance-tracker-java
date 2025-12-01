public class Expense extends Transaction {

    public Expense(int id, String description, double amount, String category, String date, String account)
    {
        super(id, description, amount, category, date, account);
    }
    public String getType()
    {
        return "EXPENSE";
    }
}
