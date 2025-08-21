public class Withdrawer implements Runnable {
    BankAccount tmp;
    long value;
    int round;
    
    /**
     * Constructor เริ่มต้น
     */
    public Withdrawer(BankAccount tmp, long value, int round) {
        this.tmp = tmp;
        this.value = value;
        this.round = round;
    }

    //วนลูปเพื่อถอนเงิน
    @Override
    public void run() {
        for(int i = 0; i < round; i++) {
            tmp.withdraw(value);
        }
    }
}
