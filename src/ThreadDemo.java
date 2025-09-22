
class ThreadDemo {
    public static void main(String args[]) {
        for (int i = 1; i <= 10; i++) {
            new NewThread("Поток-" + i);
        }
        try {
            Thread.sleep(7000);
        } catch (InterruptedException ex) {
            System.out.println("Главный поток прерван");
        }
        System.out.println("Главный поток завершён");
    }
}

