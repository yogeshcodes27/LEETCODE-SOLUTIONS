class Solution {
    public int minimumSize(int[] nums, int maxOperations) {
        int l=1,r=0;
        for(int num:nums){
            r=Math.max(r,num);
        }
        while(l<r){
            int mid=l+(r-l)/2;
            int operation=0;
            for(int num:nums){
                operation+=(num-1)/mid;
            }
            if(operation<=maxOperations)
            r=mid;
            else
            l=mid+1;
        }
        return l;
    }
}