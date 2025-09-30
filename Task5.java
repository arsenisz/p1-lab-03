package lab03;

public class Task5 {

    public static void main(String[] args) {
        printResult(2.0, 5);   // приклад
        printResult(1.0, 10);
        printResult(0.5, 3);
        printResult(-1.0, 5);  // помилка
        printResult(2.0, 40);  // помилка
    }

    public static double sumSeries(double s, int k) {
        if (s <= 0) {
            throw new IllegalArgumentException("s must be > 0, got " + s);
        }
        if (k < 1 || k >= 35) {
            throw new IllegalArgumentException("k must be 1..34, got " + k);
        }
        double sum = 0.0;
        for (int i = 1; i <= k; i++) {
            sum += Math.log10(Math.sqrt(s / (i * i)));
        }
        return sum;
    }

    static void printResult(double s, int k) {
        System.out.print("s=" + s + " k=" + k + " result=");
        try {
            System.out.println(sumSeries(s, k));
        } catch (IllegalArgumentException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }
    }
}
