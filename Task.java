import java.util.Scanner;

public class Task {
    
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);
        int nilaiMtk;
        int nilaiInggris;
        int fisika;

        System.out.println("Masukan Nilai Mtk= ");
        nilaiMtk = ns.nextInt();

        System.out.println("Masukan Nilai Inggris= ");
        nilaiInggris = ns.nextInt();
        
        System.out.println("Masukan Nilai Fisika= ");
        fisika = ns.nextInt();

        if (nilaiMtk == 75 && nilaiInggris !=75) {
            System.out.println("Lulus");
        }else{
            System.out.println("Tidak Lulus");
        }
           if (nilaiInggris > 90 || fisika < 75) {
            System.out.println("Anda Pintar");
        }else{
            System.out.println("Harus lebuh belajar"); 
        }

        ns.close();
    }
}