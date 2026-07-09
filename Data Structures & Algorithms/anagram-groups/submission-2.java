class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        ArrayList<String>res=new ArrayList<>();
         
         List<List<String>>ans=new ArrayList<>();
         if(strs.length==1){
            res.add(strs[0]);
            ans.add(res);
            return ans;
         }
         //System.out.println("Sorting");
        for(int i=0;i<strs.length;i++){
            char[] a=strs[i].toCharArray();
            Arrays.sort(a);
            String b=String.valueOf(a);
            //System.out.println(b);
            res.add(b);
        }
        //System.out.println(res.toString());
        //System.out.println("equals");
        for(int i=0;i<res.size();i++){
            List<String>rev=new ArrayList<>();
            if(strs[i]==null) continue;
            rev.add(strs[i]);
            String h=res.get(i);
            //System.out.println("h "+h);
            for(int j=i+1;j<res.size();j++){
                if(h.equals(res.get(j)) && strs[j]!=null){
                    //System.out.println("ok j "+res.get(j));

                    rev.add(strs[j]);
                    strs[j]=null;
                }

            }
            //System.out.println("rev loop"+rev.toString());
            ans.add(rev);

        }
        return ans;


    }
}
