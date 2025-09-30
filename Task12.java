package lab03;

public class Task12 {

    public static void main(String[] args) {
        printResult(1e-3);
        printResult(1e-6);
        printResult(-0.1); // помилка
    }

    public static double infiniteSum(double epsilon) {
        if (epsilon <= 0) {
            throw new IllegalArgumentException("epsilon must be > 0, got " + epsilon);
        }
        double sum = 0.0;
        int i = 1;
        while (true) {
            double term = 1.0 / (i * (i + 1));
            if (Math.abs(term) < epsilon) {
                break;
            }
            sum += term;
            i++;
        }
        return sum;
    }

    static void printResult(double epsilon) {
        System.out.print("epsilon=" + epsilon + " result=");
        try {
            System.out.println(infiniteSum(epsilon));
        } catch (IllegalArgumentException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }
    }
}
