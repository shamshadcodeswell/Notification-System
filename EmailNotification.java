public class EmailNotification implements Notification {
    RetryHandler obj;
    EmailNotification(RetryHandler obj){
        this.obj= obj;
    }
    
    
    public void send(String message){
        System.out.println("Pushing the email- "+message);
        System.out.println("failed.. trying retrys");
        obj.executeRetries(message);
    }

    
}
