class Solution {
    public int searchInsert(int[] nums, int target) {
        int i=0;
        

        while(i<=nums.length-1){
            if(nums[i]==target){
                break;
            }else if(nums[i]<target){
                i++;
            }else{
                
                break;
            }

        }
        return i;
        
    }
}