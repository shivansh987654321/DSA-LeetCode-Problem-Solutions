class Solution {
    public boolean containsDuplicate(int[] nums) {
        int n = nums.length;
        HashSet s = new HashSet();
        for(int i = 0; i < n; i++){
            s.add(nums[i]);
        }
        int m = s.size();
        if(m == n){
            return false;
        }else{
            return true;
        }
    }
}