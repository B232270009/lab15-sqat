package mn.edu.must.sqat;

/** Бүхэл тоон дээр арифметикийн дөрвөн үйлдэл гүйцэтгэнэ. */
public final class Calculator {

    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /** Хоёр тооны үржвэр. */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Хуваалтын үр дүнгийн бутархай хэсгийг хасаж бүхэл тоо буцаана.
     *
     * @throws IllegalArgumentException хуваагч тэг бол
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
