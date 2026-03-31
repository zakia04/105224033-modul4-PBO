//no1
public class Mesinkopi {
int bijiKopi;
int air;
int susu;
    //no1
    public Mesinkopi(int bijiKopi, int air, int susu) {
        this.bijiKopi = bijiKopi;
        this.air = air;
        this.susu = susu;
    }
    
    // no2
    public void isiUlangBahan(int bijiKopi, int air, int susu){
        this.bijiKopi += bijiKopi;
        this.air += air;
        this.susu += susu;
        System.out.println("Bahan Baku berhasil diisi ulang");
    }

    // no3
    public static boolean cekKetersediaanCappuccino(Mesinkopi mesin) {
        if (mesin.bijiKopi >= 15 && mesin.air >= 50 && mesin.susu >= 100) {
            return true;
        } else {
            return false;
        }
    }

    //no4
    public Mesinkopi (){
        this.bijiKopi = 0;
        this.air = 0;
        this.susu = 0;
    }

}
