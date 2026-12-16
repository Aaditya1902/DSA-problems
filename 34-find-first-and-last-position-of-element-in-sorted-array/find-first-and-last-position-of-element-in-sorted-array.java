class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        int n= start(nums, target);
        int m = end(nums, target);

        return new int[]{n,m} ;
    }

    public int start(int[] nums, int target){
        int left=0;
        int right=nums.length-1;
        int res=-1;

        while(left<=right){
            int mid = left + (right-left)/2;

            if(nums[mid]==target){
                res=mid;
                right= mid-1;
            }else if(nums[mid]<target){
                left =mid+1;
            }else{
                right=mid-1;
            }
        }
        return res;
    }

    public int end(int[] nums, int target){
        int left = 0;
        int right = nums.length-1;
        int res = -1;

        while(left<=right){
            int mid = left +(right-left)/2;

            if(nums[mid]== target){
                res=mid;
                left = mid+1;
            }else if(nums[mid]<target){
                left = mid+1;
            }else{
                right = mid-1;
            }
        }
        return res;
    }
}