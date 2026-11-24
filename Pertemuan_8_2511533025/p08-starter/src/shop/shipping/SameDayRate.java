package shop.shipping;

/** Pengiriman Same Day: Rp25.000 sampai 3 kg, lalu Rp10.000 per kg berikutnya. */
public class SameDayRate implements ShippingRate {
    private static final long BASE = 25_000L;
    private static final int BASE_KG = 3;
    private static final long EXTRA_PER_KG = 10_000L;

    @Override
    public long costFor(int grams) {
        if (grams == 0) {
            return 0;
        }
        int kg = (grams + 999) / 1000;
        return BASE + Math.max(0, kg - BASE_KG) * EXTRA_PER_KG;
    }
}
