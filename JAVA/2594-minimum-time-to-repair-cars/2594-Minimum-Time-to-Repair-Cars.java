class Solution {
    public long repairCars(int[] ranks, int cars) {
        long l=1,r=(long)ranks[0]*cars*cars;
        for(int rank:ranks){
           r=Math.min(r,(long)rank*cars*cars);
        }
        while(l<r){
            long mid=l+(r-l)/2;
            long tot=0;
            for(int rank:ranks){
                tot+=(long)Math.sqrt(mid/rank);
            }
            if(tot>=cars)
            r=mid;
            else
            l=mid+1;
        }
        return l;
    }
}