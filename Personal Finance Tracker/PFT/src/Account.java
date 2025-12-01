
import java.util.*;

public class Account {
    private String name;
    private List<Transaction> list=new ArrayList<>();

    public Account(String n){ name=n; }
    public String getName(){ return name; }

    public void add(Transaction t){ list.add(t); }
    public List<Transaction> getAll(){ return list; }

    public double getBalance(){
        double s=0;
        for(Transaction t:list) s+=t.getSignedAmount();
        return s;
    }
}
