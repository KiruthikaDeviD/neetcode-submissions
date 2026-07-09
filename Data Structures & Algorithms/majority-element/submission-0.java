class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int n=nums.length/2;
        int ans=0;
        for(int x:nums){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if(entry.getValue()>n){
                ans=entry.getKey();
            }
           
}
        return ans;
    }
}