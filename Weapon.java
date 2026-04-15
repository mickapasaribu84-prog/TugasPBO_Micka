// Blueprint untuk senjata
public class Weapon {
    // Atribut (Kebutuhan Sistem)
    String name;
    int damage;

    // Method untuk menampilkan detail senjata ke terminal
    public void showWeapon() {
        System.out.println("--- Cetak Senjata ---");
        System.out.println("Nama Senjata : " + name);
        System.out.println("Damage       : " + damage);
    }
}