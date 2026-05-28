public class Main {
    public static void main(String[] args) {
        Website website = new Website("Facebook","https://facebook.com","old");
        Subscription subscription = new Subscription("001","daily","active",website);
        User user = new User("Thinh","001","thaithinh@email.com");
        user.register(subscription);
        MonitorService service = new MonitorService();
        service.monitorWebsite(subscription);
        Notification notification = new Notification("N01","Website updated!","2026-05-5","10:00");
        CommunicationChannel channel = new EmailChannel("thaithinh@email.com");
        notification.send(channel);
    }
}
