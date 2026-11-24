package shop.service;

import java.util.List;
import shop.model.Order;
import shop.notify.NotificationChannel;
import shop.notify.SmsChannel;
import shop.util.Rupiah;

/** Meneruskan satu kejadian (pesanan dibayar) ke semua saluran notifikasi yang terdaftar. */
public class Notifier {
    private final List<NotificationChannel> channels;

    /** Bawaan: SMS saja, sehingga output ShopApp tidak berubah. */
    public Notifier() {
        this(List.of(new SmsChannel()));
    }

    public Notifier(List<NotificationChannel> channels) {
        this.channels = List.copyOf(channels);
    }

    public void notifyPaid(Order order, long amount) {
        String message = "pesanan " + order.getOrderId() + " sudah dibayar (" + Rupiah.format(amount) + ")";
        for (NotificationChannel channel : channels) {
            channel.send(order.getAddress().getRecipient(), message);
        }
    }
}
