public class Notification {

    private String notificationId;
    private String message;
    private String date;
    private String time;

    public Notification(String notificationId,
                        String message,
                        String date,
                        String time) {

        this.notificationId = notificationId;
        this.message = message;
        this.date = date;
        this.time = time;
    }

    public void send(CommunicationChannel channel) {
        channel.deliverMessage(message);
    }
}