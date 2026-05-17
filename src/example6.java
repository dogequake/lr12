import java.util.Random;

public class example6 {

    public static void main(String[] args) throws InterruptedException {

        int[] array = new int[100];
        Random random = new Random();

        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(100);
        }

        int numThreads = Runtime.getRuntime().availableProcessors();
        SumThread[] threads = new SumThread[numThreads];
        int chunkSize = array.length / numThreads;

        for (int i = 0; i < numThreads; i++) {
            int start = i * chunkSize;
            int end = (i == numThreads - 1)
                    ? array.length
                    : start + chunkSize;
            threads[i] = new SumThread(array, start, end);
            threads[i].start();
        }

        int totalSum = 0;
        for (SumThread t : threads) {
            t.join();
            totalSum += t.getSum();
        }
        System.out.println("Сумма элементов массива: " + totalSum);
    }
}

class SumThread extends Thread {

    private int[] array;
    private int start;
    private int end;
    private int sum = 0;

    public SumThread(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    public void run() {

        for (int i = start; i < end; i++) {
            sum += array[i];
        }
    }

    public int getSum() {
        return sum;
    }
}