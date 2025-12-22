package basics;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TreadDemo {

    public static void main(String[] args) {
        TreadDemo demo = new TreadDemo();
        TreadDemo demo2 = new TreadDemo();
        ExecutorService executorService = Executors.newCachedThreadPool();
        executorService.execute(demo::func1);
        executorService.execute(demo2::func1);
        executorService.shutdown();
    }


    public void func1() {
        synchronized (this) {
            for (int i = 0; i < 10; i++) {
                System.out.print(i + " ");
            }
        }
    }

    public void func(){
        synchronized (this) {
//            ....
        }
    }
}
