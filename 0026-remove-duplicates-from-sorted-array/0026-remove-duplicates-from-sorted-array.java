class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int i=0;
        int j=0;
        while(j<n){
            if(nums[j]!=nums[i]){
                i++;
                nums[i]=nums[j];
            }else{
                j++;
            }
        }
        return i+1;
    }
}