class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();

        if(root != null){
            queue.add(root);
        }

        List<Integer> res = new ArrayList<>();
        
        while(!queue.isEmpty()){
            int size =  queue.size();

            for(int i=0; i<size; i++){
            
                TreeNode node = queue.poll();
                if(i==size-1){
                    res.add(node.val);
                }
                if(node.left != null){
                    queue.add(node.left);
                }
                if(node.right != null){
                    queue.add(node.right);
                }
            }
        }
        return res;

    }
}
