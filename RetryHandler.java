public class RetryHandler {
    Retry method;
    int attempt;
    RetryHandler(int attempt, Retry retry){
        this.attempt = attempt;
        this.method = retry;
    }
    public void executeRetries(String message){
        for (int i=1; i<=attempt; i++){
            method.delay(i);
            System.out.println(" notification sent - "+message);
        }
    } 
}