class Solution {
    
    ArrayList<Integer> result;

    public int kthSmallest(TreeNode root, int k) {
        //Inorder travel- elements will be in increasing order.
        //declare list or array
        // return kth element from list
        this.result = new ArrayList<>();
        inorder(root);
        return result.get(k-1);

    }

    private void inorder(TreeNode root){
        if(root==null){
            return;
        }
        inorder(root.left);
        result.add(root.val);
        inorder(root.right);
    }
}
