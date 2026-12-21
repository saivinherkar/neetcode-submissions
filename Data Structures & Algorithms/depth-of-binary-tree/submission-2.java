class Solution {
    public int maxDepth(TreeNode root) {
        //BFS
        //Declare queue
        //Add the root
        //add the element node in the queue if at each level
        //increade the count.
        Queue<TreeNode> queue = new LinkedList<>();
        if(root != null){
            queue.add(root);
        }
        int count = 0;
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i=0; i<size; i++){
                TreeNode node = queue.poll();
                if(node.left != null){
                    queue.add(node.left);
                }if(node.right != null){
                    queue.add(node.right);
                }
            }
            count++;
        }
        return count;
    }
}