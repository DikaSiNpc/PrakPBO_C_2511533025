package shop.demo;

import shop.model.Voucher;

public class VoucherDemo {

    public static void main(String[] args) {

        // Pengujian voucher valid
        Voucher valid = new Voucher.Builder("HEMAT20", 20)
                .minimumPurchase(100_000)
                .description("Diskon belanja 20 persen")
                .build();

        System.out.println("=== Voucher Valid ===");
        System.out.println("Kode voucher: " + valid.getCode());
        System.out.println("Diskon: " + valid.getPercent() + "%");
        System.out.println("Minimal pembelian: Rp" + valid.getMinimumPurchase());
        System.out.println("Deskripsi: " + valid.getDescription());

        System.out.println();

        // Pengujian voucher tidak valid
        System.out.println("=== Voucher Tidak Valid ===");

        try {
            Voucher invalid = new Voucher.Builder("HEMAT60", 60)
                    .build();

            System.out.println("Voucher diterima: " + invalid.getCode());

        } catch (IllegalStateException e) {
            System.out.println("Voucher ditolak: " + e.getMessage());
        }
    }
}
