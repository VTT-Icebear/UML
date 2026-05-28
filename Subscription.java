public class Subscription {
    private String subscriptionId;
    private String frequency;
    private String status;

    private Website website;

    public Subscription(String subscriptionId,
                        String frequency,
                        String status,
                        Website website) {

        this.subscriptionId = subscriptionId;
        this.frequency = frequency;
        this.status = status;
        this.website = website;
    }

    public void create() {
        System.out.println("Subscription created");
    }

    public void modify() {
        System.out.println("Subscription modified");
    }

    public void cancel() {
        System.out.println("Subscription cancelled");
    }

    public Website getWebsite() {
        return website;
    }
}
