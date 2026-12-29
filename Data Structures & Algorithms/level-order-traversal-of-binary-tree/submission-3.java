//  Do using BSF
//  Declare the queue
//  Add the elements in queue.
//  Check if the queue is eemplty
//  travel left and right level by level and add the element in queue.

class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> result = new LinkedList<>();
        Queue<TreeNode> queue = new LinkedList<>();

        if(root != null){
            queue.add(root);
        }

        while(!queue.isEmpty()){
            int size = queue.size();
            LinkedList<Integer> list = new LinkedList<>();

            for(int i=0; i<size; i++){
                TreeNode temp = queue.poll();
                list.add(temp.val);

                if(temp.left != null){
                    queue.add(temp.left);
                }
                if(temp.right != null){
                    queue.add(temp.right);
                }

            }
            result.add(list);
        }

return result;
    }
}
