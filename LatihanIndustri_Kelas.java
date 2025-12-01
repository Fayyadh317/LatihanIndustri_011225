package LatihanNakPA_171125;

/**
 * Nama : AL FAYYADH BIN BOMIEDIN
 * Tarikh : 1 Dec 2025
 */
import java.util.Scanner;
public class LatihanIndustri_Kelas {
    // DECLARATION UMUM
    static Scanner input = new Scanner(System.in);
    
    // ISYTIHAR ARRAY 1D
    static String namaPelajar[];
    static int jumlahMarkah[];
    static String kategori[] = {"Disiplin","Kemahiran","Sikap"};
    
    // ISYTIHAR ARRAY 2D
    static int markahPrestasi[][];
    public static void main(String[] args) {
        int kodMenu;
        do{
            MenuUtama();
            System.out.println(""); //Selang
            System.out.print("Masukkan kod menu: "); //Prompt
            kodMenu = input.nextInt(); // Input
                      input.nextLine(); // Alter bug skip
            if(kodMenu > 4){
                System.out.println("Pilihan tidak sah! Sila masukkan pilihan 1 hingga 4.");
                kodMenu = 0;
            }
            switch(kodMenu){
                case 1:
                    InputData();
                    break;
                case 2:
                    if(namaPelajar == null){
                        System.out.println("Sila masukkan data pelajar terlebih dahulu!");
                    }
                    else{
                        Display();
                    }
                    break;
                case 3:
                    if(namaPelajar == null){
                        System.out.println("Sila masukkan data pelajar terlebih dahulu!");
                    }
                    else{
                        PelajarTerbaik();
                    }
                    break;
                case 4:
                    System.out.println("Terima kasih kerana menggunakan Sistem Penilaian Latihan Industri.");
            }
        }while(kodMenu != 4);
    }
    public static void MenuUtama(){
        System.out.println("========== SISTEM PENILAIAN LATIHAN INDUSTRI ==========");
        System.out.println("1. Masukkan Data Pelajar");
        System.out.println("2. Papar Markah Prestasi");
        System.out.println("3. Tentukan Pelajar Terbaik");
        System.out.println("4. Keluar sistem");
    }
    public static void InputData(){
        
        //Tetapkan array pada method InputData(), untuk elak if else pada switch...case tak jadi
        
        // TETAPKAN ARRAY 1D
        namaPelajar = new String[4];
        jumlahMarkah = new int[namaPelajar.length];
        
        // TETAPKAN ARRAY 2D
        markahPrestasi = new int[namaPelajar.length][jumlahMarkah.length];
        
        for(int r=0;r<namaPelajar.length;r++){
            System.out.print("Masukkan nama pelajar: ");
            namaPelajar[r] = input.nextLine();
            for(int c=0;c<kategori.length;c++){
                System.out.print("Masukkan markah "+kategori[c]+": "); //Prompt
                markahPrestasi[r][c] = input.nextInt();
                                       input.nextLine(); //Alter bug skip
                jumlahMarkah[r] += markahPrestasi[r][c];
            }
            System.out.println("--------------------------------");
        }
    }
    public static void Display(){
        
        /*
           String ayat = "Nihao";
           System.out.printf("format1,format2","Hello",ayat);
           
           Penulisan format:
            
           %-15s
        
           % = bermula format/"Ini ialah format"
           - = padding kiri / padding kanan (skip -)
           15 = nilai aksara yang ditetapkan
           s = String
        
           d = int, f = double, b = boolean, c = char
                    . = format berapa
                        titik perpuluhan
           
           %-3.2f
           
           System.out.printf("%-4s%-6s","Ali","Adam");
           *PENTING: Untuk data kita align-left, format pertama WAJIB sebelah kiri (ada -)
           
           [Ali_][__Adam]
           Ali    Adam
            
           [Adam_Anis] F = [3][%-5s]
        */
        
        // HEADER
        
        System.out.printf("%-15s","Pelajar");
        for(int i=0;i<kategori.length;i++){
            System.out.printf("%-15s",kategori[i]);
        }
        System.out.printf("%-15s","Jumlah");
        System.out.println(""); //Selang
        
        //CONTENT
        
        for(int r=0;r<namaPelajar.length;r++){
            System.out.printf("%-15s",namaPelajar[r]);
            for(int c=0;c<kategori.length;c++){
                System.out.printf("%-15s",markahPrestasi[r][c]);
            }
            System.out.printf("%-15s",jumlahMarkah[r]);
            System.out.println(""); //Selang
        }
        
    }
    public static String CariPelajarTerbaik(int markah[][], int kategoriArray){
        //Declare yang WAJIB untuk cari rank
        double tertinggi = -1; //Nilai tertinggi berubah mengikut hasil dapatan loop
        String namaPenerima = "";
        
        // Pengiraan ranking
        for(int i=0;i<namaPelajar.length;i++){
            if(markah[i][kategoriArray] > tertinggi){
                tertinggi = markah[i][kategoriArray];
                namaPenerima = namaPelajar[i];
            }
        }
        
        return namaPenerima;
    }
    public static String CariPelajarTerbaikSemua(){
        //Declare yang WAJIB untuk cari rank
        double tertinggi = -1; //Nilai tertinggi berubah mengikut hasil dapatan loop
        String namaPenerima = "";
        
        //Pengiraan ranking
        for(int i=0;i<namaPelajar.length;i++){
            if(jumlahMarkah[i] > tertinggi){
                tertinggi = jumlahMarkah[i];
                namaPenerima = namaPelajar[i];
            }
        }
        
        return namaPenerima;
    }
    public static void PelajarTerbaik(){
        System.out.printf("%-25s%2s%10s","Pelajar Terbaik Keseluruhan",":",CariPelajarTerbaikSemua()+"\n");
        System.out.printf("%-25s%2s%10s","Disiplin Terbaik",":",CariPelajarTerbaik(markahPrestasi,0)+"\n");
        System.out.printf("%-25s%2s%10s","Kemahiran Terbaik",":",CariPelajarTerbaik(markahPrestasi,1)+"\n");
        System.out.printf("%-25s%2s%10s","Sikap Terbaik",":",CariPelajarTerbaik(markahPrestasi,2)+"\n");
    }
}
