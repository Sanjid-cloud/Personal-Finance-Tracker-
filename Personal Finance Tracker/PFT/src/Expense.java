import java.time.LocalDate;

public class Expense extends Transaction {
    public Expense(LocalDate d,double a,String desc,String c){
        super(d,a,desc,c);
    }
    
    public Expense(String id,LocalDate d,double a,String desc,String c){
        super(id,d,a,desc,c);
    }
    
    public String getType(){ return "EXPENSE"; }
    public double getSignedAmount(){ return -getAmount(); }
}