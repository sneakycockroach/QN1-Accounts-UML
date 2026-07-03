import java.util.ArrayList;
import java.util.List;

public class Customer implements Statement {
    private String name;
    private List<Account> accounts = new ArrayList<>();

    public Customer(String name) {
        this.name = name;
    }

    public void addAccount(Account a) {
        if (a != null) {
            accounts.add(a);
        }
    }

    public double totalWorth() {
        double total = 0;
        for (Account a : accounts) {
            total += a.getBalance();
        }
        return total;
    }

    @Override
    public String generateStatement() {
        StringBuilder sb = new StringBuilder();
        sb.append("Customer: ").append(name).append("\n");
        for (Account a : accounts) {
            sb.append(a.generateStatement()).append("\n");
        }
        sb.append("Total Worth: ").append(totalWorth());
        return sb.toString();
    }
}