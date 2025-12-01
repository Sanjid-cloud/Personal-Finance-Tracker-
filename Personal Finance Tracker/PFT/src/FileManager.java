import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileManager {

    public static void save(Account a, String path) throws IOException {
        if(a==null) throw new IllegalArgumentException("Account cannot be null");
        if(path==null || path.isBlank()) throw new IllegalArgumentException("Path cannot be empty");

        Path target = Paths.get(path);
        if(target.getParent()!=null && !Files.exists(target.getParent())){
            Files.createDirectories(target.getParent());
        }

        try(BufferedWriter bw = Files.newBufferedWriter(target)){
            bw.write("ACCOUNT," + a.getName());
            bw.newLine();

            int lineNumber = 1;
            for (Transaction t : a.getAll()) {
                bw.write(t.toCSV(lineNumber++));
                bw.newLine();
            }
        }
    }

    public static Account load(String path) throws IOException {
        if(path==null || path.isBlank()) throw new IllegalArgumentException("Path cannot be empty");
        Path target = Paths.get(path);
        if (!Files.exists(target)) {
            throw new FileNotFoundException("File not found: " + path);
        }

        Account a;
        try(BufferedReader br = Files.newBufferedReader(target)){
            String first = br.readLine();
            if(first==null || !first.startsWith("ACCOUNT,")){
                throw new IOException("Invalid file format.");
            }
            String name = first.substring(8);               // after "ACCOUNT,"
            a = new Account(name);

            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                try{
                    a.add(Transaction.fromCSV(line));
                }catch(IllegalArgumentException e){
                    System.out.println("Skipping malformed line: "+e.getMessage());
                }
            }
        }

        System.out.println("\nFile loaded successfully!");
        System.out.println("Account: " + a.getName());
        System.out.println("Transactions loaded: " + a.getAll().size());
        System.out.println("\nTransaction List:");
        for (Transaction t : a.getAll()) {
            System.out.println(t.getType() + " " + t.getDate() + " " +
                               t.getAmount() + " " + t.getCategory() + " " + t.getDescription());
        }
        System.out.println("\nBalance: " + a.getBalance());

        return a;
    }
}