class Solution {
    public int majorityElement(int[] nums) {
        int cand=nums[0];
        int c=0;
        int i=0;
        while(i<nums.length){
            if(cand==nums[i]){
                c++;
            }
            else if(c==0){
                cand=nums[i];
            }
            else{
                c--;
            }
            i++;
        }
        return cand;
    }
}