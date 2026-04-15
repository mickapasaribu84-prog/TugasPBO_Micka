public class Main {
    public static void main(String[] args) {
        // Buat akun baru sesuai instruksi
        BankAccount akunMicka = new BankAccount("123456", "Micka");

        System.out.println("Nasabah: " + akunMicka.getOwnerName());
        
        // Uji coba sesuai instruksi soal:
        akunMicka.deposit(500000);   // Nilai positif
        akunMicka.deposit(-10000);   // Nilai minus (Harus Error)
        akunMicka.withdraw(600000);  // Melebihi saldo (Harus Error)
        akunMicka.withdraw(200000);  // Tarik benar

        System.out.println("Saldo Akhir: Rp" + akunMicka.getBalance());
    }
}