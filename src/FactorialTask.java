import java.math.BigInteger;
import java.util.concurrent.RecursiveTask;

class FactorialTask extends RecursiveTask<BigInteger> {
    private static final int THRESHOLD = 20; // размер диапазона для прямого расчёта
    private final long start;
    private final long end;

    // передаём n
    public FactorialTask(long n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }
        this.start = 1;
        this.end = n;
    }

    // Внутренний конструктор для разбиения на подзадачи
    private FactorialTask(long start, long end) {
        this.start = start;
        this.end = end;
    }

    @Override
    protected BigInteger compute() {
        if (end < start) {
            return BigInteger.ONE;
        }

        long range = end - start;
        if (range <= THRESHOLD) {
            return directProduct(start, end);
        }

        long mid = (start + end) >>> 1;
        FactorialTask left = new FactorialTask(start, mid);
        FactorialTask right = new FactorialTask(mid + 1, end);

        // Запускаем одну подзадачу
        left.fork();
        // Вторую считаем в текущем потоке
        BigInteger rightResult = right.compute();
        // Дожидаемся результата первой
        BigInteger leftResult = left.join();

        return leftResult.multiply(rightResult);
    }

    private static BigInteger directProduct(long from, long to) {
        BigInteger result = BigInteger.ONE;
        for (long i = from; i <= to; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }
}
