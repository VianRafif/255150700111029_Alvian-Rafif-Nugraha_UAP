import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class GoDriveRentalSystem {
    private ArrayList<Kendaraan> daftarKendaraan;

    public GoDriveRentalSystem() {
        this.daftarKendaraan = new ArrayList<>();
        daftarKendaraan.add(new Mobil("MBL01", "Toyota Avanza", 350000, 7));
        daftarKendaraan.add(new Mobil("MBL02", "Daihatsu Sigra", 300000, 7));
        daftarKendaraan.add(new Mobil("MBL03", "Honda Brio", 280000, 5));
        daftarKendaraan.add(new Motor("MTR01", "Honda Vario", 80000, "Matik"));
        daftarKendaraan.add(new Motor("MTR02", "Yamaha NMAX", 100000, "Matik"));
        daftarKendaraan.add(new Motor("MTR03", "Kawasaki KLX", 90000, "Manual"));
    }

    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);
        System.out.printf("[INFO] Kendaraan berhasil ditambahkan: %s (%s)\n", k.getNamaKendaraan(),
                k.getKodeKendaraan());
    }

    public void tampilkanDaftarKendaraan() {
        System.out.println();
        System.out.println("=== DAFTAR ARMADA GODRIVE ===");
        for (int i = 0; i < daftarKendaraan.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarKendaraan.get(i).tampilInfo();
        }
    }

    public void sewaKendaraan(String kode, int lamaSewa) throws KendaraanTidakTersediaException {
        Kendaraan kendaraan = null;
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                kendaraan = k;
                break;
            }
        }

        if (kendaraan == null || !kendaraan.isTersedia()) {
            throw new KendaraanTidakTersediaException("Kendaraan dengan kode " + kode +
                    " gagal disewa. Alasan: Kendaraan sedang disewa atau tidak ditemukan!");
        }

        Scanner inputSewa = new Scanner(System.in);
        System.out.print("Apakah Anda Member VIP? (y/n): ");
        String vipInput = inputSewa.nextLine().trim();
        boolean isVip = vipInput.equalsIgnoreCase("y");

        double biayaDasarHarianTotal = kendaraan.hitungBiayaDasar(lamaSewa);
        double biayaTambahan = 0;
        String labelTambahan = "";

        if (kendaraan instanceof Mobil) {
            Mobil m = (Mobil) kendaraan;
            if (m.getJumlahKursi() > 5) {
                biayaTambahan = 50000;
                labelTambahan = "Tambahan Kursi (>5) : Rp 50,000";
            }
        } else if (kendaraan instanceof Motor) {
            Motor mot = (Motor) kendaraan;
            if (mot.getJenisTransmisi().equalsIgnoreCase("Matik")) {
                biayaTambahan = 10000 * lamaSewa;
                labelTambahan = "Tambahan Asuransi (Matik): Rp " + String.format(Locale.US, "%,.0f", biayaTambahan);
            }
        }

        double diskonDurasi = 0;
        if (lamaSewa > 7) {
            diskonDurasi = 0.05 * (biayaDasarHarianTotal + biayaTambahan);
        }

        double diskonVip = 0;
        if (isVip) {
            diskonVip = 0.10 * (biayaDasarHarianTotal + biayaTambahan);
        }

        double totalBiayaAkhir = biayaDasarHarianTotal + biayaTambahan - diskonVip - diskonDurasi;

        kendaraan.setTersedia(false);

        System.out.println();
        System.out.println("=== TRANSAKSI SEWA GODRIVE ===");
        System.out.println("Kendaraan Berhasil Disewa!");
        System.out.println(
                "Unit               : " + kendaraan.getNamaKendaraan() + " (" + kendaraan.getKodeKendaraan() + ")");
        System.out.println("Lama Sewa          : " + lamaSewa + " hari");
        System.out.printf(Locale.US, "Biaya Dasar Harian : Rp %,.0f\n", biayaDasarHarianTotal);
        if (!labelTambahan.isEmpty()) {
            System.out.println(labelTambahan);
        }
        if (diskonDurasi > 0) {
            System.out.printf(Locale.US, "Diskon Sewa >7 Hari: -Rp %,.0f\n", diskonDurasi);
        }
        if (isVip) {
            System.out.printf(Locale.US, "Diskon Member VIP (10%%): -Rp %,.0f\n", diskonVip);
        }
        System.out.println("--------------------------------------");
        System.out.printf(Locale.US, "TOTAL BIAYA AKHIR: Rp %,.0f\n", totalBiayaAkhir);
    }

    public void kembalikanKendaraan(String kode) {
        Kendaraan kendaraan = null;
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                kendaraan = k;
                break;
            }
        }

        if (kendaraan == null) {
            System.out.println("[ERROR] Kendaraan dengan kode " + kode + " tidak ditemukan.");
            return;
        }

        if (kendaraan.isTersedia()) {
            System.out
                    .println("[INFO] Kendaraan dengan kode " + kode + " sudah berada di armada (tidak sedang disewa).");
        } else {
            kendaraan.setTersedia(true);
            System.out.printf("[INFO] Kendaraan %s (%s) berhasil dikembalikan. Status: Tersedia.\n",
                    kendaraan.getNamaKendaraan(), kendaraan.getKodeKendaraan());
        }
    }
}
