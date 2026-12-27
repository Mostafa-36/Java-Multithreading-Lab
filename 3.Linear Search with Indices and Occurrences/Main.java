import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int SIZE = 900;
    private static final int NUM_THREADS = 3;
    private static final List<Integer> foundPlaces = new ArrayList<>();
    private static volatile int occurrencesCount  = 0;
    private static int chunkSize = (int) Math.ceil((double) SIZE / NUM_THREADS);

    private static final Object lock = new Object();

    private static void SearchIndicesOccurrences(int threadId, int[] arr, int key){
        int start = threadId * chunkSize;
        int end = Math.min(start + chunkSize, arr.length);

        for(int i = start; i < end; i++){
            if(arr[i] == key){
                synchronized(lock){
                    foundPlaces.add(i);
                    occurrencesCount++;
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException{
        int[] arr = new int[SIZE];

        for(int i = 0; i < SIZE; i++){
            arr[i] = (int) (Math.random() * 100);
        }

        Thread[] threads = new Thread[NUM_THREADS];

        int key = 5;

        for(int i = 0; i < NUM_THREADS; i++){
            int threadId = i;
            
            threads[i] = new Thread(()->{
                SearchIndicesOccurrences(threadId, arr, key);
            });

            threads[i].start();
        }

        for(int i = 0; i < NUM_THREADS; i++){
            threads[i].join();
        }

        if(foundPlaces.isEmpty()){
            System.out.println("Elements not found in the array.");
        }else{
            System.out.println("Element found " + occurrencesCount + " times at places:");
            for(int idx : foundPlaces){
                System.out.print(idx + " ");
            }
        }
    }
}

