import java.util.Arrays;
import java.util.stream.LongStream;

public class FactorialSequentialAndParallelStreams {

    public static void main(String[] args){
        long[] longArray = new long[1000];

        for(int i=0; i<longArray.length; i++){
            longArray[i] = i + 1;
        }

        // Calculate Sum of Factorials using Sequential Stream
        long startTime = System.currentTimeMillis();

        long sequentialSum = Arrays.stream(longArray)
                .map(FactorialSequentialAndParallelStreams::factorial)
                .sum();

        long endTime = System.currentTimeMillis();
        System.out.println("Sequential Sum of Factorials : " + sequentialSum);
        System.out.println("Time taken by Sequential Stream : " + (endTime - startTime) + "ms");

        // Calculate Sum of Factorials using Parallel Stream
        startTime = System.currentTimeMillis();

        long parallelSum = Arrays.stream(longArray)
                .parallel()
                .map(FactorialSequentialAndParallelStreams::factorial)
                .sum();

        endTime = System.currentTimeMillis();
        System.out.println("Parallel Sum of Factorials : " + parallelSum);
        System.out.println("Time taken by Parallel Stream : " + (endTime - startTime) + "ms");
    }

    public static long factorial(long number){
        return LongStream.rangeClosed(1, number)
                .reduce(1, (long a, long b) -> a * b);
    }

}