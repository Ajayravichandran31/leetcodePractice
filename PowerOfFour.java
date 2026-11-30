public class PowerOfFour {
    public boolean isPowerOfFour(int n) {
        return n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0;
    }

    public static void main(String[] args) {
        PowerOfFour obj = new PowerOfFour();
        System.out.println(obj.isPowerOfFour(16));
        System.out.println(obj.isPowerOfFour(5));
        System.out.println(obj.isPowerOfFour(1));
    }
}