import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        ArrayList<Pegawai> daftar = new ArrayList<>();
        int menu;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Penambahan Pegawai Tetap");
            System.out.println("2. Penambahan Pegawai Harian");
            System.out.println("3. Tampilkan List Pegawai");
            System.out.println("0. Exit");
            System.out.print("Pilih menu: ");

            menu = Integer.parseInt(in.nextLine());
            if (menu == 1){
                System.out.print("Nama: ");
                String nama = in.nextLine();
                System.out.print("Id: ");
                String id = in.nextLine();
                System.out.print("Posisi: ");
                String posisi = in.nextLine();
                System.out.print("Gaji Bulanan: ");
                double gaji = Double.parseDouble(in.nextLine());
                
                daftar.add(new PegawaiTetap(nama, id, posisi, gaji));
                System.out.println("Penambahan Pegawai Tetap Berhasil!");
            } else if (menu == 2){
                System.out.print("Nama: ");
                String nama = in.nextLine();
                System.out.print("Id: ");
                String id = in.nextLine();
                System.out.print("Posisi: ");
                String posisi = in.nextLine();
                System.out.print("Jam Kerja: ");
                int jam = Integer.parseInt(in.nextLine());
                System.out.print("Upah per Jam: ");
                double upah = Double.parseDouble(in.nextLine());

                daftar.add(new PegawaiHarian(nama, id, posisi, jam, upah));
                System.out.println("Penambahan Pegawai Harian Berhasil!");
            } else if (menu == 3){
                for (Pegawai emp : daftar) {
                    System.out.println("------------");
                    System.out.println("Nama     : " + emp.getNama());
                    System.out.println("ID       : " + emp.getIdPegawai());
                    System.out.println("Posisi   : " + emp.getPosisi());
                    System.out.println("Gaji     : Rp. " + emp.hitungGaji());
                }
            }
        } while (menu != 0);
    }
}