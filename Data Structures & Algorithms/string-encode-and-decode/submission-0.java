class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb=new StringBuilder();
          for(String a:strs){
             sb.append(a.length()+"#"+a);
          }
          System.out.println(sb);
          return sb.toString();
    }

    public List<String> decode(String str) {
      List<String>ans=new ArrayList<>();
      //int start=0,end=str.length()-1;
      StringBuilder sb=new StringBuilder();
      //int len=lengtH(str,0);
      //for(int i=0;i<len;i++){
        //sb.append(s.charAt(i));
      //}
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!='#'){
            sb.append(str.charAt(i));
            continue;
            }
            int len=Integer.parseInt(sb.toString());
            sb=new StringBuilder();
            int start=i+1,end=len+start;
            for(int j=start;j<end;j++){
                sb.append(str.charAt(j));
            }
            ans.add(sb.toString());
            i=end-1;
            sb=new StringBuilder();


        }
 

      

      return ans;
    }
    
}
