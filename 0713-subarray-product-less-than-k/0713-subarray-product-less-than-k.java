class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k<=1){
            return 0;
        }
        int actual =0;
        int n = nums.length;
        int left =0;
        int prod = 1;
        for(int right=0;right<n;right++){
            prod*=nums[right];
            while(prod>=k){
                prod/=nums[left];
                left++;
            }
            actual +=right-left+1;
        }
        return actual;
    }
}