public class GuessNumberHigherOrLower {
    private static int pickedNumber = 6;

    private static int guess(int num) {
        if (num == pickedNumber) {
            return 0;
        } else if (num > pickedNumber) {
            return -1;
        } else {
            return 1;
        }
    }

    public static int guessNumber(int n) {
        int low = 1;
        int high = n;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int res = guess(mid);

            if (res == 0) {
                return mid;
            } else if (res == -1) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println(guessNumber(n));
    }
}