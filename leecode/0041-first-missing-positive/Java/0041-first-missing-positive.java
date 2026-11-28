class Solution {
    public int firstMissingPositive(int[] nums) {
        
        HashSet<Integer> set = new HashSet<>();
        int n=nums.length;

        for(int i=0;i<n;i++)
        {
            if(nums[i]<1 || nums[i]>n)
            {
                continue;
            }
            set.add(nums[i]);
        }

        for(int i=1;i<=n;i++)
        {
            if(!set.contains(i))
            {
                return i;
            }
        }
        return n+1;
    }
}