class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum=0;
        for(int i:nums){
            sum+=i;
        }
        int avg=0;
        int n=nums.length;
        long s=0;
        int ans=0;
        long diff=Long.MAX_VALUE;
        for(int i=0;i<n;i++){
            s+=nums[i];
            long la=s/(i+1);
            long ra=i==n-1?0:(sum-s)/(n-i-1);
            if(Math.abs(la-ra)<diff){
                ans=i;
                diff=Math.abs(la-ra);
            }
            
        }
        return ans;
    }
}