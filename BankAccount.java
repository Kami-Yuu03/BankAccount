public class BankAccount {
    //เก็บเงินเป็นหน่วย สตางค์ แทน
    private long balance = 0;
    // long เป็น int ที่มีขนาดใหญ่กว่า
    //การฝากเงินเข้า
    public synchronized void deposit(long amount){
        balance += amount;
    }
    //การถอนเงิน
    public synchronized void withdraw(long amount){
        if(balance >= amount)
            balance -= amount;
    }
    //เรียกใช้เงิน
    public long getBalance(){
        return balance;
    }
}
