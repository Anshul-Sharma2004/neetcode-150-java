class Solution {
    public int findDuplicate(int[] nums) {
        int n= nums.length,  ans=0, s=nums[0], f=nums[nums[0]];
        while(s != f){
           s= nums[s];
           f=nums[nums[f]];
        }
        f = 0;
        while(s != f){
            s=nums[s];
            f=nums[f];
        }
        ans=s;
        
        return ans;

    }
}
