import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GoDriveRentalSystem system = new GoDriveRentalSystem();
        Scanner scanner = new Scanner(System.in);
        int pilihan = 0;

        while (pilihan != 5) {
            System.out.println("\n======= MENU GO DRIVE RENTAL SYSTEM =======");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Daftar Armada");
            System.out.println("3. Sewa Kendaraan");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            try {
                pilihan = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Masukan menu harus berupa angka numerik!");
                continue;
            }

            switch (pilihan) {
                case 1:
                    try {
                        System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
                        String jenis = scanner.nextLine().trim().toLowerCase();

                        System.out.print("Masukkan kode kendaraan: ");
                        String kode = scanner.nextLine().trim();

                        System.out.print("Masukkan nama kendaraan: ");
                        String nama = scanner.nextLine().trim();

                        System.out.print("Masukkan harga sewa per hari: ");
                        double harga = Double.parseDouble(scanner.nextLine().trim());

                        if (jenis.equals("mobil")) {
                            System.out.print("Masukkan kapasitas kursi: ");
                            int kursi = Integer.parseInt(scanner.nextLine().trim());
                            system.tambahKendaraan(new Mobil(kode, nama, harga, kursi));
                        } else if (jenis.equals("motor")) {
                            System.out.print("Masukkan jenis transmisi (Matik/Manual): ");
                            String transmisi = scanner.nextLine().trim();
                            system.tambahKendaraan(new Motor(kode, nama, harga, transmisi));
                        } else {
                            System.out.println("[ERROR] Jenis kendaraan tidak valid (Gunakan 'mobil' atau 'motor').");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Gagal menambahkan data. Pastikan format angka harga/kursi benar.");
                    }
                    break;

                case 2:
                    system.tampilkanDaftarKendaraan();
                    break;

                case 3:
                    try {
                        System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
                        String kodeSewa = scanner.nextLine().trim();

                        System.out.print("Masukkan durasi sewa (dalam hari): ");
                        int durasi = Integer.parseInt(scanner.nextLine().trim());

                        system.sewaKendaraan(kodeSewa, durasi);
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Durasi sewa harus berupa angka.");
                    } catch (KendaraanTidakTersediaException e) {
                        System.err.println("Exception in thread \"main\" " + e);
                        for (StackTraceElement element : e.getStackTrace()) {
                            System.err.println("\tat " + element);
                        }
                        try {
                            Thread.sleep(150);
                        } catch (InterruptedException ie) {
                        }
                    }
                    break;

                case 4:
                    System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
                    String kodeKembali = scanner.nextLine().trim();
                    system.kembalikanKendaraan(kodeKembali);
                    break;

                case 5:
                    System.out.println("Terima kasih telah menggunakan layanan sistem GoDrive!");
                    break;

                default:
                    System.out.println("[ERROR] Pilihan menu di luar rentang alternatif (1-5).");
            }
        }
        scanner.close();
    }
}
