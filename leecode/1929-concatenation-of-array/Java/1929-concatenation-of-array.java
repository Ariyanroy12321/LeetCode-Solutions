class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int[] arr=new int[n*2];

        for(int i=0;i<=n/2;i++)
        {
            arr[i]=nums[i];
            arr[n-i-1]=nums[n-i-1];
            arr[i+n]=nums[i];
            arr[2*n-i-1]=nums[n-i-1];
        }
        return arr;
    }
}