class MyTask implements Runnable {
    public void run() {
        System.out.println("Runnable thread is running");
    }
}

class RunnableDemo {
    public static void main(String[] args) {
        MyTask obj = new MyTask();

        Thread t = new Thread(obj);
        t.start();
    }
}