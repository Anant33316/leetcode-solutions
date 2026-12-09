class Solution {
    public int strStr(String haystack, String needle) {
        int i =0;
        int j=0;
        int target;
        while(i<haystack.length()){
            if(haystack.charAt(i)==needle.charAt(j)){
                target=i;
                while(i<haystack.length() && j<needle.length()
      && haystack.charAt(i)==needle.charAt(j)){
                    i++;j++;
                    if(j==needle.length()){
                        return target;
                    }
                }
                j=0;
                i=target+1;
            }
            else{
                i++;
            }
        }
        return -1;
    }
}