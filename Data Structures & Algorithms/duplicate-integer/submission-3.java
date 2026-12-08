class Solution {
    public boolean hasDuplicate(int[] nums) {
        //Input: nums = [1, 2, 3, 3, 4] 
        //O(n)
        HashSet<Integer> set = new HashSet<Integer>();
        for(int i: nums){
            if(!set.contains(i)){
                set.add(i);
            }
            else return true;
        }
        return false;
    }
}

