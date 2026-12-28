class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        int n = nums1.length;
        int m = nums2.length;
        for(int num : nums1){
            set1.add(num);
        }
        for(int temp : nums2){
            if(set1.contains(temp)){
                set2.add(temp);
            }
        }
        int k = set2.size();
        int [] ans = new int[k];
        int i = 0;
        for(int temp2 : set2){
            ans[i++] = temp2;
        }
        return ans;
    }
}