import java.util.Arrays;

public class SequentialAndParallelStreams {

    public static void main(String[] args){
        int[] intArray = new int[1000000];
        Arrays.fill(intArray, 2);

        // Calculate Sum of Squares using Sequential Stream
        long startTime = System.currentTimeMillis();

        long sequentialSum = Arrays.stream(intArray)
                .map(num -> num * num)
                .sum();

        long endTime = System.currentTimeMillis();
        System.out.println("Sequential Sum : " + sequentialSum);
        System.out.println("Time taken by Sequential Stream : " + (endTime - startTime) + "ms");

        // Calculate Sum of Squares using Parallel Stream
        startTime = System.currentTimeMillis();

        long parallelSum = Arrays.stream(intArray)
                .parallel()
                .map(num -> num * num)
                .sum();

        endTime = System.currentTimeMillis();
        System.out.println("Parallel Sum : " + parallelSum);
        System.out.println("Time taken by Parallel Stream : " + (endTime - startTime) + "ms");
    }

}