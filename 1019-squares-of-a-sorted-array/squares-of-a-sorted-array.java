
class Solution {
    public int[] sortedSquares(int[] nums) {
        int n=nums.length;
        int left=0,right=n-1,k=n-1;
        int[] result=new int[n];
        while(left<=right){
            int leftValue=Math.abs(nums[left]);
            int rightValue=Math.abs(nums[right]);
           if(leftValue>rightValue){
            result[k]=leftValue*leftValue;
            left++;
           }else{
            result[k]=rightValue*rightValue;
            right--;
           }
           k--;
        }
        return result;    
}
}