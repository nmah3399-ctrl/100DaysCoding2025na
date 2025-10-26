import java.util.Scanner;

public class Day49 {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("masukkan umur\t:");
        int umur = n.nextInt();
        
        String status = umur >= 17  ? "sudah memiliki ktp" : "belum memiliki";
        System.out.println("hasilnya "+ status);
                                    
    }     
}
