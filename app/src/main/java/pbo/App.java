package pbo;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan berat paket (kg): ");
        double berat = input.nextDouble();

        System.out.print("Masukkan jarak pengiriman (km): ");
        double jarak = input.nextDouble();

        System.out.println("Pilih layanan:");
        System.out.println("1. Reguler");
        System.out.println("2. Express");
        System.out.println("3. Same Day");
        System.out.print("Pilihan: ");
        int pilihan = input.nextInt();

        Pengiriman pengiriman;

        switch (pilihan) {
            case 1:
                pengiriman = new Reguler(berat, jarak);
                break;
            case 2:
                pengiriman = new Express(berat, jarak);
                break;
            case 3:
                pengiriman = new SameDay(berat, jarak);
                break;
            default:
                System.out.println("Pilihan tidak valid!");
                input.close();
                return;
        }

        pengiriman.tampilkanRincian();
        input.close();
    }

    public Object getGreeting() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getGreeting'");
    }
}
