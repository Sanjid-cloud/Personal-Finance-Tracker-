import java.time.LocalDate;

public abstract class Transaction {
    private LocalDate date;
    private double amount;
    private String description;
    private String category;

    public Transaction(LocalDate date, double amount, String desc, String cat) {
        this.date = date;
        this.amount = amount;
        this.description = desc;
        this.category = cat;
    }

    public Transaction(String ignoredId, LocalDate date, double amount, String desc, String cat) {
        this(date, amount, desc, cat);
    }

    public LocalDate getDate() { return date; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }

    public abstract String getType();
    public abstract double getSignedAmount();

    public String toCSV(int lineNumber) {
        return lineNumber + "," + getType() + "," + date.toString() + "," + amount + "," +
               category + "," + description.replace(",", " ");
    }

    public static Transaction fromCSV(String line) {
        if(line==null || line.isBlank()) throw new IllegalArgumentException("Empty line");
        String[] p = line.split(",", 6);
        if(p.length<6) throw new IllegalArgumentException("Line missing fields: "+line);
        LocalDate d;
        double amt;
        try{
            d = LocalDate.parse(p[2]);
            amt = Double.parseDouble(p[3]);
        }catch(Exception e){
            throw new IllegalArgumentException("Invalid data in line: "+line);
        }
        String desc = p[5];
        String cat = p[4];

        if ("INCOME".equals(p[1]))
            return new Income(p[0], d, amt, desc, cat);
        else if ("EXPENSE".equals(p[1]))
            return new Expense(p[0], d, amt, desc, cat);
        else
            throw new IllegalArgumentException("Unknown transaction type: "+p[1]);
    }
}