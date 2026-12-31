class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>>  ans =new ArrayList<>();
        List<Integer> temp= new ArrayList<>();

        boolean [] arr=new boolean[nums.length];
        back(nums, arr, temp, ans);

        return ans;

    }
    void back(int[] nums, boolean[] arr, List<Integer> temp,
    List<List<Integer>> ans){
        if(temp.size()==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }

        for(int i=0; i<nums.length; i++){
            if(!arr[i]){
                arr[i]=true;
                temp.add(nums[i]);
                back(nums, arr,temp, ans);
                temp.remove(temp.size()-1);
                arr[i]=false;

            
            }
        }

}
}