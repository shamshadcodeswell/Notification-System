public class IncrementalDelayRetry implements Retry {
    public void delay(int attempt){
        System.out.println("Incremental delay retry.... attempt -"+attempt);
    }
    
}
