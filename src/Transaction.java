public abstract class Transaction
{
    private int id;
    private String description;
    private double amount;
    private String category;
    private String date;
    private String account;
    public Transaction(int id, String description, double amount, String category, String date, String account)
    {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.account = account;
    }
    public int getId()
    {
        return id;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public double getAmount()
    {
        return amount;
    }
    public void setAmount(double amount)
    {
        this.amount = amount;
    }
    public String getCategory()
    {
        return category;
    }
    public void setCategory(String category)
    {
        this.category = category;
    }
    public String getDate()
    {
        return date;
    }
    public void setDate(String date)
    {
        this.date = date;
    }
    public String getAccount()
    {
        return account;
    }
    public void setAccount(String account)
    {
        this.account = account;
    }
    public abstract String getType();
    public String toString()
    {
        return "#" + id + " [" + getType() + "] " + description + " | amount=" + amount + ", category='" + category + '\'' + ", date=" + date + ", account='" + account + '\'';
    }
}
