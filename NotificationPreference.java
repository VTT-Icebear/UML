public class NotificationPreference {
    private String channel;
    private String frequency;

    public NotificationPreference(String channel,
                                  String frequency) {

        this.channel = channel;
        this.frequency = frequency;
    }

    public void setPreference(String channel,
                              String frequency) {

        this.channel = channel;
        this.frequency = frequency;
    }

    public String getChannel() {
        return channel;
    }
}
