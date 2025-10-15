import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner girdi = new Scanner(System.in);
        Scanner klavye =new Scanner(System.in);
        System.out.println("Birinci sayıyı giriniz.");
        int a = girdi.nextInt();
        System.out.println("İkinci sayıyı giriniz.");
        int b = girdi.nextInt();
        System.out.println("Üçgenin tabanının uzunluğunu giriniz.");
        double taban=klavye.nextDouble();
        System.out.println("Üçgenin kenar uzunluğunu giriniz.");
        double kenar=klavye.nextDouble();
        double cevre=kenar*3;
        double yukseklik = (Math.sqrt(3) / 2) * kenar;
        double alan=taban*yukseklik/2;


        int toplam=a+b;
        int fark=a-b;
        int carpim=a*b;
        double bolum=(double)a/b;

        System.out.println("Toplam="+toplam);
        System.out.println("Fark="+fark);
        System.out.println("Çarpım="+carpim);
        System.out.println("Bölüm="+bolum);
        System.out.println("Üçgenin alanı:" + alan);
        System.out.println("Üçgenin çevresi:" + cevre);

    }
}

