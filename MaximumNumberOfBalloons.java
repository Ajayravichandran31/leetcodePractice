public class MaximumNumberOfBalloons {
    public int maxNumberOfBalloons(String text) {
        int[] freq = new int[26];

        for (char ch : text.toCharArray()) {
            freq[ch - 'a']++;
        }

        int b = freq['b' - 'a'];
        int a = freq['a' - 'a'];
        int l = freq['l' - 'a'] / 2;
        int o = freq['o' - 'a'] / 2;
        int n = freq['n' - 'a'];

        int min = Math.min(b, a);
        min = Math.min(min, l);
        min = Math.min(min, o);
        min = Math.min(min, n);

        return min;
    }

    public static void main(String[] args) {
        MaximumNumberOfBalloons sol = new MaximumNumberOfBalloons();
        System.out.println(sol.maxNumberOfBalloons("nlaebolko"));
        System.out.println(sol.maxNumberOfBalloons("loonbalxballpoon"));
        System.out.println(sol.maxNumberOfBalloons("leetcode"));
    }
}