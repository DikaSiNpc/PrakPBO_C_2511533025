package shop.notify;

/** Saluran notifikasi ke pembeli. */
public interface NotificationChannel {
    void send(String recipient, String message);
}
