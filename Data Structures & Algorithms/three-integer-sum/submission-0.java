class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        //Sort the Array
        //Declare three pointer
            //l=0, i=0, r = nums.length-1;
        //Boundry check
            //if the number doest have negative return false.
        //Sum all the elements.
            //if sum <0 == l++
            //if sum>0 == r--
            //else add th in list.
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        for(int i=0; i<nums.length; i++){
            if(nums[i]>0) break;                        
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int l = i+1;
            int r = nums.length-1;
            while(l<r){
                int sum = nums[i] + nums[l] +nums[r];
                if(sum>0){
                    r--;
                }else if(sum<0){
                    l++;
                }else{
                    res.add(Arrays.asList(nums[i],nums[l],nums[r]));
                    l++;
                    r--;
                    while(l<r && nums[l]==nums[l-1]){
                        l++;
                    }
                }
            }
        }
    return res;
    }
}