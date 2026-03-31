public class User1 {
    String nama, nomorTelepon;
    int saldo = 0;

    public User1(String nama, String nomorTelepon) {
        this.nama = nama;
        this.nomorTelepon = nomorTelepon;
    }

    public void PengisianDana(){
        int setoran = 0;
        if (setoran < 10000) {
            System.out.println("Anda tidak bisa melakukan pengisian dana!");
        } else {
            saldo += setoran;
            System.out.println("Pengisian dana berhasil! Saldo Anda sekarang: " + saldo);
        }
    }

    public void PelunasanTagihan(){
        int tagihan = 0;
        if (tagihan > saldo) {
            System.out.println("Saldo Anda tidak cukup untuk melakukan pelunasan tagihan!");
        } else {
            saldo -= tagihan;
            System.out.println("Pelunasan tagihan berhasil! Saldo Anda sekarang: " + saldo);
        }

    }
}
