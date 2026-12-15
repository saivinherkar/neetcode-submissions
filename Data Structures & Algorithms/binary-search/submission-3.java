class Solution {
    public int search(int[] nums, int target) {

//Provided that array is sorted.
//find the mid in the array
// check the mid with target -
    //if the target is larget than mid then move to move the left pointer to mid+1.
    //if the target is smaller than mid then move the right pointer to mid-1

    int l = 0;
    int r = nums.length-1;

    for(int i=0; i<nums.length; i++){
        int mid = l+(r-l)/2;
        if(nums[i]<target){
            l = mid+1;
        }else if(nums[i]>target){
            r = mid-1;
        }else{
            return i;
        }
    }
return -1;
    }
}





