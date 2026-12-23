
class Solution {

List<List<Integer>> result;

public List<List<Integer>> pathSum(TreeNode root, int targetSum) {

    this.result = new ArrayList<>();
    helper(root,0,targetSum, new ArrayList<>());
    return result;
    }

    private void helper(TreeNode root, int currSum, int target, 
    List<Integer> path){

        //base
        if(root ==null){
            return;
        }

        //logic
        currSum += root.val;
        ArrayList<Integer> newlist = new ArrayList<>(path);
        newlist.add(root.val);
        if(root.left == null && root.right==null){
            if(currSum == target){
                result.add(newlist);
            }
        }
        //recurse
        helper(root.left, currSum, target, newlist);
        helper(root.right, currSum, target, newlist);

    }

}
