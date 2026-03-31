public class FixedDelayRetry implements Retry {
    public void delay(int attempt){
        System.out.println("Fixed delay retry.... attempt - "+attempt);
    }
}
