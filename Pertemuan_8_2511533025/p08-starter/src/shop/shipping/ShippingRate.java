package shop.shipping;

/** Aturan tarif pengiriman yang bisa ditukar. */
public interface ShippingRate {
    /** Ongkir (rupiah) untuk total berat tertentu; 0 gram berarti tidak ada barang yang dikirim. */
    long costFor(int grams);
}
