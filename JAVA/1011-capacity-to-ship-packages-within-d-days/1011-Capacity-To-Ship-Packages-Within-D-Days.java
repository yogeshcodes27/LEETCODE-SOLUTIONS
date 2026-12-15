class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int l=0;
        int r=0;
        for(int i=0;i<weights.length;i++){
            l=Math.max(l,weights[i]);
            r+=weights[i];
        }
        while(l<r){
            int mid=l+(r-l)/2;
            int count=1,sum=0;
            for(int wt:weights){
                if(wt+sum<=mid){
                    sum+=wt;
                }
                else{
                    count++;
                    sum=wt;
                }
            }
            if(count<=days)
            r=mid;
            else
            l=mid+1;
        }
        return l;
    }
}