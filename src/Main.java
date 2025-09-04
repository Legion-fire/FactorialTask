import java.math.BigInteger;
import java.util.concurrent.ForkJoinPool;

public class Main {
    public static void main(String[] args) {
        int n = 50; // Вычисление факториала для числа 10
        ForkJoinPool forkJoinPool = new ForkJoinPool();
        try (forkJoinPool) {
            FactorialTask factorialTask = new FactorialTask(n);
            BigInteger result = forkJoinPool.invoke(factorialTask);
            System.out.println("Факториал " + n + "! = " + result);
        }
    }
}