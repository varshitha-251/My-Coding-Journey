class Shared {
    synchronized void message() {
        System.out.println("Thread is waiting");

        try {
            wait();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Thread resumed");
    }

    synchronized void wakeUp() {
        notify();
    }
}

class InterThreadCommunication {
    public static void main(String[] args) throws InterruptedException {
        Shared s = new Shared();

        Thread t1 = new Thread(() -> s.message());
        Thread t2 = new Thread(() -> s.wakeUp());

        t1.start();

        Thread.sleep(1000);
        t2.start();
    }
}