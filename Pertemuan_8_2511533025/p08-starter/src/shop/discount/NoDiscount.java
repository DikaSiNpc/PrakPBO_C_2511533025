package shop.discount;

/** Tanpa diskon (member biasa). */
public class NoDiscount implements DiscountStrategy {
    @Override
    public long discountFor(long subtotal) {
        return 0;
    }
}
