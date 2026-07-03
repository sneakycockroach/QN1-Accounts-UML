public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("Alice");
        Customer customer2 = new Customer("Bob");

        Account savings = new SavingsAccount("SA123", 1000.0, 3.5);
        Account current = new CurrentAccount("CA456", 500.0, 200.0);

        savings.deposit(250.0);
        savings.withdraw(100.0);
        ((SavingsAccount) savings).addInterest();

        current.deposit(150.0);
        current.withdraw(600.0);

        customer.addAccount(savings);
        customer.addAccount(current);
        customer2.addAccount(new SavingsAccount("SA789", 200.0, 2.0));

        System.out.println(customer.generateStatement());
        System.out.println(current.generateStatement());
        System.out.println("Total worth for " + customer2.totalWorth());
    }
}
