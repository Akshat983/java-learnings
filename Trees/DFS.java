package JavaByKK.Trees;

import java.util.Stack;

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

    public void dfs(TreeNode root) {
        if(root == null) {
            return;
        }
        Stack<TreeNode> st = new Stack<>();
        st.push(root);
        while(!st.isEmpty()) {
            TreeNode node = st.pop();
            System.out.println(node.val + " ");
            if(node.right != null) st.push(node.right);
            if(node.left != null) st.push(node.left);
        }
    }
}
