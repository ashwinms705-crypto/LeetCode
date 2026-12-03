class Solution {
    public int maxProduct(int[] nums) {
        int l=1;
        int n=nums.length;
        int r=1;
        int maxi=nums[0];
        for(int i=0;i<n;i++){
            if(l==0) l=1;
            if(r==0) r=1;
            l*=nums[i];
            r*=nums[n-i-1];
            maxi=Math.max(maxi,Math.max(l,r));
        }
        return maxi;
    }
}