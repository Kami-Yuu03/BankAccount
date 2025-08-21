public class Depositer implements Runnable {
    BankAccount tmp;
    long value;
    int round;

    /**
     * Constructor เริ่มต้น
     */
    public Depositer(BankAccount tmp, long value, int round){
        this.tmp = tmp;
        this.value = value;
        this.round = round;
    }  

    //วนลูปเพื่อฝากเงิน
    @Override
    public void run() {
        for(int i = 0; i < round; i++) {
            tmp.deposit(value);
        }
    }
    
}
