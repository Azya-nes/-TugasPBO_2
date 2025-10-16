package jarakbumi;

public class WaktuCahaya {
    public static void main(String[] args) {
        double jarakBumiBulanKm = 384_400;           
        double jarakBumiMatahariKm = 152_100_000;    
        double kecepatanCahayaKmPerS = 300_000;    

        double waktuDetikKeBulan = jarakBumiBulanKm / kecepatanCahayaKmPerS;
        double waktuDetikKeMatahari = jarakBumiMatahariKm / kecepatanCahayaKmPerS;

        double detikKeMenit = 1.0 / 60;
        System.out.println("Ke bulan: " + waktuDetikKeBulan + " detik (" 
                           + (waktuDetikKeBulan / 60) + " menit, " 
                           + (waktuDetikKeBulan / 3600) + " jam)");

        System.out.println("Ke matahari: " + waktuDetikKeMatahari + " detik (" 
                           + (waktuDetikKeMatahari / 60) + " menit, " 
                           + (waktuDetikKeMatahari / 3600) + " jam)");
    }
}