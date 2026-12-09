class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int left = 0;
        int right =arr.length-1;
        int n = arr.length;
        while(left<=right){
            int mid = (left+right)/2;
            if(mid<n && arr[mid]<arr[mid+1]){
                left=mid+1;
            }
            else if(mid>0 && arr[mid]<arr[mid-1]){
                right=mid-1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
}