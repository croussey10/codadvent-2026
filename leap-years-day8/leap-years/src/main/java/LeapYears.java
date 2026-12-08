public class LeapYears {

    public static boolean isLeap(int number) {
        if (isDivisibleBy400(number)) return true;
        if (isDivisbleBy100(number)) return false;
        if (isDivisibleBy4(number)) return true;
        return false;
    }

    private static boolean isDivisibleBy4(int number) {
        return number % 4 == 0;
    }

    private static boolean isDivisbleBy100(int number) {
        return number % 100 == 0;
    }

    private static boolean isDivisibleBy400(int number) {
        return number % 400 == 0;
    }
}
