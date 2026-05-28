public class EmailChannel implements CommunicationChannel {

    private String emailAddress;

    public EmailChannel(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public void deliverMessage(String message) {

        System.out.println(
            "EMAIL TO "
            + emailAddress
            + ": "
            + message
        );
    }
}
