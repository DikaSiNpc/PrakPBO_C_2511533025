package shop.tantangan;

import shop.discount.NoDiscount;
import shop.exception.PaymentFailedException;
import shop.model.Address;
import shop.model.Order;
import shop.model.PhysicalProduct;
import shop.payment.QrisPayment;
import shop.service.CheckoutService;
import shop.service.InvoicePrinter;
import shop.service.Notifier;
import shop.service.OrderCalculator;
import shop.shipping.RegularRate;
import shop.shipping.SameDayRate;
import tools.NimParams;

/** Demo Tantangan A: ongkir reguler vs Same Day tanpa mengubah CheckoutService. */
public class TantanganA {
    public static void main(String[] args) throws PaymentFailedException {
        PhysicalProduct tas = new PhysicalProduct("TAS", "Tas Anyaman Pandan", 150_000, 800);
        PhysicalProduct rendang = new PhysicalProduct("RDG", "Rendang Kemasan 500g", 120_000, 500);

        System.out.println(">>> Reguler (ongkir per kg NIM)");
        checkout(new OrderCalculator(new RegularRate(NimParams.ratePerKg())),
                new Order("TA-REG", new Address("Rina", "Surabaya")).add(tas, 1));

        System.out.println(">>> Same Day, 0,8 kg (Rp25.000 sampai 3 kg)");
        checkout(new OrderCalculator(new SameDayRate()),
                new Order("TA-SD1", new Address("Rina", "Surabaya")).add(tas, 1));

        System.out.println(">>> Same Day, 4,8 kg (Rp25.000 + 2 kg x Rp10.000)");
        checkout(new OrderCalculator(new SameDayRate()),
                new Order("TA-SD2", new Address("Rina", "Surabaya")).add(tas, 1).add(rendang, 8));
    }

    private static void checkout(OrderCalculator calculator, Order order) throws PaymentFailedException {
        new CheckoutService(calculator, new InvoicePrinter(), new Notifier())
                .checkout(order, new NoDiscount(), new QrisPayment());
    }
}
