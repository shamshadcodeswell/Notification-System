public class Main {
    public static void main(String[] args) {
        
    
    RetryHandler handler =  new RetryHandler(3, new IncrementalDelayRetry());
    EmailNotification email = new EmailNotification(handler);
    String message = " hi buy this";
    email.send(message);
    
}
}