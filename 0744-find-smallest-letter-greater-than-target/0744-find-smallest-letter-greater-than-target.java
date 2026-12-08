class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int left=0;
        int right=letters.length-1;
        int n = letters.length;
        int min = Integer.MAX_VALUE;
        while(left<=right){
            int mid=(left+right)/2;
            if(letters[mid]>target){
                min=Math.min(min,letters[mid]-target);
                right=mid-1;
            }
            else if(letters[mid]<target){
                left=mid+1;
            }
            else{
                left=mid+1;
            }
        }
        if(min == Integer.MAX_VALUE){
            return letters[0];
        }
        return (char)(min+target);
    }
}