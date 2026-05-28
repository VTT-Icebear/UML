public class Website {
    private String websiteID;
    private String url;
    private String lastUpdate;

    public Website(String websiteID,
                   String url,
                   String lastUpdate) {

        this.websiteID = websiteID;
        this.url = url;
        this.lastUpdate = lastUpdate;
    }

    public boolean checkUpdate(String newUpdate) {

        if (!newUpdate.equals(lastUpdate)) {
            lastUpdate = newUpdate;
            return true;
        }

        return false;
    }

    public String getUrl() {
        return url;
    }
}
