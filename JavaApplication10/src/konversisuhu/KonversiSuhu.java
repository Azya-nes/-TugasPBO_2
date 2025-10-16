package konversisuhu;

public class KonversiSuhu {
    public static void main(String[] args) {
        
        double C = 10;  
        double F = 15;  
        double R = 5;   
        double c_Ke_F = (C * 9.0 / 5.0) + 32;      
        double f_Ke_C = (F - 32) * 5.0 / 9.0;      
        double c_Ke_R = C * 4.0 / 5.0;             
        double r_Ke_C = R * 5.0 / 4.0;            
        double f_Ke_R = (F - 32) * 4.0 / 9.0;      
        double r_Ke_F = (R * 9.0 / 4.0) + 32;      
        
        System.out.println("--- Konversi Celcius ke Fahrenheit ---");
        System.out.println(C+ " C = " + c_Ke_F + "°F");
        System.out.println(F+ " F = " + f_Ke_C + "°C\n");

        System.out.println("--- Celcius ke Reamur ---");
        System.out.println(C+ " C = " + c_Ke_R + "°R");
        System.out.println(R+ " R = " + r_Ke_C + "°C\n");

        System.out.println("--- Fahrenheit ke Reamur ---");
        System.out.println(F+ " F = " + f_Ke_R + "°R");
        System.out.println(R+ " R  " + r_Ke_F + "°F");
    }
    
}