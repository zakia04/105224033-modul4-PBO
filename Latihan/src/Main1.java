public class Main1 {
    public static void main(String[] args) {
        Mesinkopi mesinLobby = new Mesinkopi(); //no1

        mesinLobby.isiUlangBahan(100, 500, 1000); //no2 

        if (Mesinkopi.cekKetersediaanCappuccino(mesinLobby)) { //no3
            System.out.println("Cappuccino tersedia");
        } else {
            System.out.println("Cappuccino tidak tersedia");
        }

        System.out.println("Jumlah biji kopi: " + mesinLobby.bijiKopi);
        System.out.println("Jumlah air: " + mesinLobby.air);
        System.out.println("Jumlah susu: " + mesinLobby.susu);

        Mesinkopi mesinKedua = new Mesinkopi(0,0,0); //no4


    }
    
}
