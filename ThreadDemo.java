class MyThread extends Thread {
    MyThread(String name) {
        super(name);
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " (extends Thread) : " + i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println("Interrupted");
            }
        }
    }
}

class MyTask implements Runnable {
    public void run() {
        Thread t = Thread.currentThread();
        for (int i = 1; i <= 5; i++) {
            System.out.println(t.getName() + " (implements Runnable) : " + i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println("Interrupted");
            }
        }
    }
}

public class ThreadDemo {
    public static void main(String[] args) {
        MyThread t1 = new MyThread("Thread-A");
        Thread t2 = new Thread(new MyTask(), "Thread-B");

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);

        System.out.println(t1.getName() + " priority: " + t1.getPriority());
        System.out.println(t2.getName() + " priority: " + t2.getPriority());

        t1.start();
        t2.start();

        System.out.println("Is Thread-A alive: " + t1.isAlive());

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }

        System.out.println("Is Thread-A alive: " + t1.isAlive());
        System.out.println("Is Thread-B alive: " + t2.isAlive());
        System.out.println("Main thread finished");
    }
}
