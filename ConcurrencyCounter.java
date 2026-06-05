public class ConcurrencyCounter {

    //First thread counts up from 0 to 20
    static class CountUp implements Runnable {
        public void run() {
            System.out.println("Thread 1 counting from 0 to 20:");

            for (int i = 0; i <= 20; i++) {
                System.out.println(i);

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    System.out.println("Thread 1 was interrupted.");
                }
            }

            System.out.println("Thread 1 finished counting up.");
        }
    }

    //Second thread counts down from 20 to 0
    static class CountDown implements Runnable {
        public void run() {
            System.out.println("Thread 2 counting down from 20 to 0:");

            for (int i = 20; i >= 0; i--) {
                System.out.println(i);

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    System.out.println("Thread 2 was interrupted.");
                }
            }

            System.out.println("Thread 2 finished counting down.");
        }
    }

    public static void main(String[] args) {
        System.out.println("Java Concurrency Counter Program Started");

        Thread threadOne = new Thread(new CountUp());
        threadOne.start();

        try {
            threadOne.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted while waiting for thread one.");
        }

        Thread threadTwo = new Thread(new CountDown());
        threadTwo.start();

        try {
            threadTwo.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted while waiting for thread two.");
        }

        System.out.println("Java Concurrency Counter Program Finished");
    }
}