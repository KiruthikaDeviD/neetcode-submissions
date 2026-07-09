class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int start=0,end=people.length-1,boat=0;
        while(start<=end){
            int sum=people[start]+people[end];
            if(sum==limit){
                boat+=1;
                start++;
                end--;
            }else if(sum>limit){
                boat+=1;
                end--;
            }else{
                boat+=1;
                start++;
                end--;

            }
            
                    
        }
        return boat;
    }
}