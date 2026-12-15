class Solution {
    public void moveZeroes(int[] nums) {
        int n=nums.length;
        int i=0;
        int j=0;
        while(i<n && nums[i]!=0){
            i++;
        }
        while(j<n){
            if(j>i && nums[j]!=0){
                if(i<n) swap(nums,i,j);
                while(i<n && nums[i]!=0){
                    i++;
                }
            }
            j++;
        }
    }
    public void swap(int[] nums, int i, int j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}