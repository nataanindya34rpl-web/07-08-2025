import java.util.Scanner;



public class BelanjaBarangNatav5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input nama dan harga barang pertama
        System.out.print("Nama Barang1: ");
        String namaBarang1 = input.nextLine();
        System.out.print("Harga Barang1: ");
        double hargaBarang1 = input.nextDouble();
        input.nextLine(); // membersihkan newline

        // Input nama dan harga barang kedua
        System.out.print("Nama Barang2: ");
        String namaBarang2 = input.nextLine();
        System.out.print("Harga Barang2: ");
        double hargaBarang2 = input.nextDouble();

        // Output
        System.out.println("================================");
        System.out.println("Barang yang dibeli: " + namaBarang1 + " dan " + namaBarang2);
        System.out.println("Harga: " + (int)hargaBarang1 + " dan " + (int)hargaBarang2);

    }
    
}
