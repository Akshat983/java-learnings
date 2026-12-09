package JavaByKK.Trees;

public class DFS {
    private static class TreeNode {
        int val;
        DFS.TreeNode left;
        DFS.TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    
}
