
class Solution {
    public boolean isBalanced(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();

        if (root != null) {
            queue.add(root);
        }

        while (!queue.isEmpty()) {
            TreeNode n = queue.poll();

            int height1 = getHeight(n.left);
            int height2 = getHeight(n.right);

            if (Math.abs(height1 - height2) > 1) {
                return false;
            }

            if (n.left != null) {
                queue.add(n.left);
            }

            if (n.right != null) {
                queue.add(n.right);
            }
        }

        return true;
    }

    private int getHeight(TreeNode node) {
        if (node == null) return 0;

        int left = getHeight(node.left);
        int right = getHeight(node.right);

        return 1 + Math.max(left, right);
    }
}
