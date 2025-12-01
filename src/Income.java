public class Income extends Transaction {

    public Income(int id, String description, double amount, String category, String date, String account)
    {
        super(id, description, amount, category, date, account);
    }
    public String getType()
    {
        return "INCOME";
    }
}
