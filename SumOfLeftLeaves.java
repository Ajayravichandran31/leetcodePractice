public class SumOfLeftLeaves {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public int sumOfLeftLeaves(TreeNode root) {
        return helper(root, false);
    }

    private int helper(TreeNode node, boolean isLeft) {
        if (node == null) {
            return 0;
        }
        if (isLeft && node.left == null && node.right == null) {
            return node.val;
        }
        return helper(node.left, true) + helper(node.right, false);
    }

    public static void main(String[] args) {
        SumOfLeftLeaves solution = new SumOfLeftLeaves();
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(solution.sumOfLeftLeaves(root));
    }
}