package JavaByKK.Trees;

public class PathExists {
    private static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {}
        TreeNode(int val) { this.val = val; }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public boolean exists(TreeNode root, int[] path) {
        return helper(root, path, 0);
    }

    public boolean helper(TreeNode node, int[] path, int level) {
        if (node == null || level >= path.length) return false;

        if (node.val != path[level]) return false;

        if (node.left == null && node.right == null && level == path.length - 1)
            return true;

        return helper(node.left, path, level + 1) ||
                helper(node.right, path, level + 1);
    }
}