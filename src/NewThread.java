class NewThread implements Runnable {
    private Thread thread;

    public NewThread(String name) {
        thread = new Thread(this, name);
        System.out.println("Создан " + thread.getName());
        thread.start();
    }

    @Override
    public void run() {
        System.out.println(thread.getName() + " запущен");
        for (int i = 5; i > 0; i--) {
            System.out.println(thread.getName() + " - проход " + (6 - i) + ": " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(thread.getName() + " прерван");
            }
        }
        System.out.println(thread.getName() + " завершен");
    }
}
