import java.util.Random;

public class example5 {

    public static void main(String[] args) throws InterruptedException {

        int[] array = new int[100];
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(1000);
        }
        int numThreads = Runtime.getRuntime().availableProcessors();
        MaxThread[] threads = new MaxThread[numThreads];
        int chunkSize = array.length / numThreads;

        for (int i = 0; i < numThreads; i++) {
            int start = i * chunkSize;
            int end = (i == numThreads - 1)
                    ? array.length
                    : start + chunkSize;
            threads[i] = new MaxThread(array, start, end);
            threads[i].start();
        }

        int max = Integer.MIN_VALUE;
        for (MaxThread t : threads) {

            t.join();

            if (t.getMax() > max) {
                max = t.getMax();
            }
        }
        System.out.println("Максимальный элемент: " + max);
    }
}

class MaxThread extends Thread {
    private int[] array;
    private int start;
    private int end;
    private int max = Integer.MIN_VALUE;

    public MaxThread(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    public void run() {

        for (int i = start; i < end; i++) {

            if (array[i] > max) {
                max = array[i];
            }
        }
    }

    public int getMax() {
        return max;
    }
}