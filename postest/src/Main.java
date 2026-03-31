import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        User1 duitKu = new User1();

        System.out.println("Selamat datang di aplikasi DuitKu!");
        System.out.print("Silakan masukkan nama Anda: ");
        String nama = input.nextLine();
        System.out.print("Silakan masukkan nomor telepon Anda: ");
        String nomorTelepon = input.nextLine();

        System.out.println("Silahkan Pilih Menu:");
        System.out.println("1. Pengisian Dana");
        System.out.println("2. Pelunasan Tagihan");
        System.out.print("Pilihan Anda: ");
        int pilihan = input.nextInt();

        while (pilihan != 0) {
            switch (pilihan) {
                case 1:
                    System.out.println("Masukkan jumlah dana yang ingin diisi: ");
                    int setoran = input.nextInt();
                    duitKu.PengisianDana(setoran);

                    break;
                case 2:
                    System.out.println("Masukkan jumlah tagihan yang ingin dilunasi: ");
                    int tagihan = input.nextInt();
                    duitKu.PelunasanTagihan(tagihan);
                    break;
                    
            default:
                System.out.println("Pilihan tidak valid!");
            }
        }
    }
    
}
