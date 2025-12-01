import java.time.LocalDate;

public class Income extends Transaction {
    public Income(LocalDate d,double a,String desc,String c){
        super(d,a,desc,c);
    }
    
    public Income(String id,LocalDate d,double a,String desc,String c){
        super(id,d,a,desc,c);
    }
    
    public String getType(){ return "INCOME"; }
    public double getSignedAmount(){ return getAmount(); }
}