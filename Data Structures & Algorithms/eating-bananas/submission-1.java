class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left=1, max=piles[0];
        for(int i=0; i<=piles.length-1; i++){
            if(max < piles[i]){
                max=piles[i];
            }
        }
        
        int ans=max;
        while(left <= max){
            int mid=left + (max - left)/2;
            long totalHrs = 0L;
            for(int i=0; i<=piles.length-1; i++){
                int getHrs= piles[i]/mid;
                totalHrs += getHrs;
                if(piles[i] % mid != 0){
                    totalHrs++;
                }if(totalHrs > h){
                    break;
                }
            }

            if(totalHrs <=h){
                ans=mid;
                max= mid-1;
            }else{
                left= mid+1;
            }
        }

        return ans;
    }
}
