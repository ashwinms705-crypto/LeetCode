class Solution {
    public void sortColors(int[] nums) {
        int l=0;
        int mid=0;
        int h=nums.length-1;
        while(mid<=h){
            if(nums[mid]==0){
                int temp=nums[l];
                nums[l]=nums[mid];
                nums[mid]=temp;
                mid++;
                l++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else{
                int temp=nums[h];
                nums[h]=nums[mid];
                nums[mid]=temp;
                h--;
            }
        }
    }
}