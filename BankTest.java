import java.util.ArrayList;

public class BankTest {
    public static void main(String[] args) {
        BankAccount a = new BankAccount();
        ArrayList<Thread> t = new ArrayList<>();
        int NUM_DEPOSITOR = 2;
        int NUM_WITHDRAWER = 2;
        int VALUE = 100;
        int ROUND = 10000;
        // สร้างคนฝาก 2 คน
        for(int i = 0; i < NUM_DEPOSITOR; i++) {
            Thread x = new Thread(new Depositer(a, VALUE, ROUND));
            t.add(x);
        }

        for(int i = 0; i < NUM_WITHDRAWER; i++) {
            Thread y = new Thread(new Withdrawer(a, VALUE, ROUND));
            t.add(y);
        }
        
        // สั่งทำงาน
        for(Thread thread : t) {
            thread.start();
        }
        // ทำงานจนเสร็จ
        try {
            for(Thread thread : t) {
                thread.join();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Exception value : " + ((NUM_DEPOSITOR*VALUE*ROUND) - (NUM_WITHDRAWER*VALUE*ROUND)));
        System.out.println("Real value : " + a.getBalance());
    }
}