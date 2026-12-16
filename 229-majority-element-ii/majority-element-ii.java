
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ls = new ArrayList<>();
        HashMap<Integer, Integer> mpp = new HashMap<>();
        int n = nums.length;
        int mini = (n/3) + 1;

        for( int i = 0; i < n; i++){
            int val = nums[i];
            int count = mpp.getOrDefault(val, 0)+1;
            mpp.put(val, count);

            if(count == mini) ls.add(val);

            if(ls.size() == 2) break;

        }
        Collections.sort(ls);
        return ls;
    }
}