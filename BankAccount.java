public class BankAccount {
    // 1. Atribut Private (Wajib untuk nilai Sangat Baik)
    private String accountNumber;
    private String ownerName;
    private double balance;

    // 2. Constructor
    public BankAccount(String accountNumber, String ownerName) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = 0.0;
    }

    // 3. Getter
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }

    // 4. Method Nabung
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("ERROR: Jumlah setoran harus lebih dari 0!");
        } else {
            balance += amount;
            System.out.println("Berhasil setor: Rp" + amount);
        }
    }

    // 5. Method Tarik Tunai
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("ERROR: Saldo tidak cukup! (Saldo Anda: Rp" + balance + ")");
        } else if (amount <= 0) {
            System.out.println("ERROR: Jumlah penarikan tidak valid!");
        } else {
            balance -= amount;
            System.out.println("Berhasil tarik: Rp" + amount);
        }
    }
}