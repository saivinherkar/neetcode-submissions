class Solution {

    TreeNode prev;
    boolean flag;
    public boolean isValidBST(TreeNode root) {
        this.flag = true;
        inorder(root);
        return flag;
    }

    public void inorder(TreeNode root){
        if(root == null) return;

        inorder(root.left);
        
        if (prev != null && prev.val>=root.val){
            flag = false;
        }
        prev= root;
        inorder(root.right);
        
    }
}
