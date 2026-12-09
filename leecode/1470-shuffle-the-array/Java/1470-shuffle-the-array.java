class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] arr =new int[n*2];
        int x=0;
        for(int i=0;i<n;i++)
        {
            arr[x]=nums[i];
            x++;
            arr[x]=nums[n+i];
            x++;
        }
        return arr;
    }
}