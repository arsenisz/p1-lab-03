package lab03;

public class Task6 {

    public static void main(String[] args) {
        printResult(4.0, 1);   // sqrt(4)=2
        printResult(4.0, 2);   // 1/sqrt(4)=0.5
        printResult(4.0, 3);   // sum k*t = (1+2+3)*4=24
        printResult(-4.0, 1);  // помилка
    }

    public static double x(double t, int i) {
        if (t <= 0) {
            throw new IllegalArgumentException("t must be >0, got " + t);
        }
        if (i < 1) {
            throw new IllegalArgumentException("i must be >=1, got " + i);
        }
        if (i == 1) {
            return Math.sqrt(t);
        } else if (i == 2) {
            return 1.0 / Math.sqrt(t);
        } else {
            double sum = 0.0;
            for (int k = 1; k <= i; k++) {
                sum += k * t;
            }
            return sum;
        }
    }

    static void printResult(double t, int i) {
        System.out.print("t=" + t + " i=" + i + " result=");
        try {
            System.out.println(x(t, i));
        } catch (IllegalArgumentException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }
    }
}
