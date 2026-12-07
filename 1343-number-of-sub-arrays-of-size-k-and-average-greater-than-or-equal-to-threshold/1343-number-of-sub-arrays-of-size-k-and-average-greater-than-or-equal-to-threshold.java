class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n=arr.length;
        int actual=0;
        for(int i=0;i<n;i++){
            int sum=0;
            int count=0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
                count++;
                if(count==k){
                    if((sum/k)>=threshold){
                        actual++;
                    }
                    break;
                }
            }
        }
        return actual;
    }
}