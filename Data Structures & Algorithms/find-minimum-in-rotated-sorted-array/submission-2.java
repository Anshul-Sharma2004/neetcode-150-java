class Solution {
    public int findMin(int[] nums) {
         int leftSide=0, rightSide=nums.length-1; 

        while(leftSide < rightSide){
            int mid= leftSide + (rightSide - leftSide)/2;

            if(nums[mid] > nums[rightSide]){
                leftSide= mid+1;
                               
            }else{
                
                rightSide = mid; 
            } 

             
        }  

        return nums[leftSide]; 
           
    }
}
