import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class FinanceTracker {
    Scanner sc=new Scanner(System.in);
    List<Account> accounts=new ArrayList<>();
    DateTimeFormatter fmt=DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args){
        new FinanceTracker().run();
    }

    void run(){
        while(true){
            System.out.println("\n1. Create account");
            System.out.println("2. Add transaction");
            System.out.println("3. View transactions");
            System.out.println("4. Summary");
            System.out.println("5. Save");
            System.out.println("6. Load");
            System.out.println("7. Exit");
            String c=sc.nextLine().trim();
            try{
                switch(c){
                    case "1": create(); break;
                    case "2": add(); break;
                    case "3": view(); break;
                    case "4": summary(); break;
                    case "5": save(); break;
                    case "6": load(); break;
                    case "7": return;
                    default:
                        System.out.println("Invalid option. Please choose 1-7.");
                }
            }catch(Exception e){
                System.out.println("Error: "+e.getMessage());
            }
        }
    }

    Account pick() {
        if(accounts.isEmpty()){
            System.out.println("No accounts available. Create one first.");
            return null;
        }
        for(int i=0;i<accounts.size();i++)
            System.out.println((i+1)+". "+accounts.get(i).getName());
        System.out.print("Select: ");
        try{
            int n=Integer.parseInt(sc.nextLine())-1;
            if(n<0||n>=accounts.size()){
                System.out.println("Invalid selection.");
                return null;
            }
            return accounts.get(n);
        }catch(NumberFormatException e){
            System.out.println("Please enter a valid number.");
            return null;
        }
    }

    void create(){
        System.out.print("Name: ");
        accounts.add(new Account(sc.nextLine()));
    }

    void add() {
        Account a=pick();
        if(a==null) return;
        System.out.print("1=Income, 2=Expense: ");
        String t=sc.nextLine();
        System.out.print("Amount: ");
        double amt;
        try{
            amt=Double.parseDouble(sc.nextLine());
        }catch(NumberFormatException e){
            System.out.println("Invalid amount.");
            return;
        }
        if(amt<=0){
            System.out.println("Amount must be positive.");
            return;
        }
        System.out.print("Date (dd-MM-yyyy): ");
        LocalDate d;
        try{
            d=LocalDate.parse(sc.nextLine(),fmt);
        }catch(Exception e){
            System.out.println("Invalid date. Use dd-MM-yyyy.");
            return;
        }
        System.out.print("Category: ");
        String cat=sc.nextLine();
        System.out.print("Description: ");
        String desc=sc.nextLine();
        if(t.equals("1")) a.add(new Income(d,amt,desc,cat));
        else if(t.equals("2")) a.add(new Expense(d,amt,desc,cat));
        else System.out.println("Unknown transaction type.");
    }

    void view() {
        Account a=pick();
        if(a==null) return;
        for(Transaction t:a.getAll()){
            System.out.println(t.getType()+" "+t.getDate().format(fmt)+" "+t.getAmount()+" "+t.getCategory()+" "+t.getDescription());
        }
    }

    void summary() {
        Account a=pick();
        if(a==null) return;
        System.out.println("Balance: "+a.getBalance());
    }

    void save() {
        Account a=pick();
        if(a==null) return;
        System.out.print("Path (ending .csv): ");
        String path=sc.nextLine();
        if(!path.endsWith(".csv")){
            System.out.println("Please provide a .csv file path.");
            return;
        }
        try{
            FileManager.save(a,path);
            System.out.println("Account saved to "+path);
        }catch(Exception e){
            System.out.println("Failed to save: "+e.getMessage());
        }
    }

    void load() {
        System.out.print("Path: ");
        String path = sc.nextLine();
        try{
            Account a=FileManager.load(path);
            accounts.removeIf(acc -> acc.getName().equals(a.getName()));
            accounts.add(a);
            System.out.println("Loaded account: " + a.getName());
        }catch(Exception e){
            System.out.println("Failed to load: "+e.getMessage());
        }
    }
}