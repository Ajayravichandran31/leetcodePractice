class VersionControl {
    private int bad;

    public VersionControl(int bad) {
        this.bad = bad;
    }

    public boolean isBadVersion(int version) {
        return version >= bad;
    }
}

public class FirstBadVersion extends VersionControl {
    public FirstBadVersion(int bad) {
        super(bad);
    }

    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        FirstBadVersion sol = new FirstBadVersion(4);
        System.out.println(sol.firstBadVersion(5));
    }
}