class EmailNotificationService implements NotificationService {
    @Override
    public void sendReceipt(Email email, Money total) {
        System.out.println("Sending real email to " + email);
    }
}