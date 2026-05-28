public class SMSChannel implements CommunicationChannel {

    private String phoneNumber;

    public SMSChannel(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void deliverMessage(String message) {

        System.out.println(
            "SMS TO "
            + phoneNumber
            + ": "
            + message
        );
    }
}
