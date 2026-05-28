public class MonitorService {

    public boolean detectUpdate(Website website,
                                String newContent) {

        return website.checkUpdate(newContent);
    }

    public void monitorWebsite(Subscription subscription) {

        Website website = subscription.getWebsite();

        System.out.println(
            "Monitoring: "
            + website.getUrl()
        );
    }
}