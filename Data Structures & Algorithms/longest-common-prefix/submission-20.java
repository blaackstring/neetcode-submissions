class Solution {
    public String longestCommonPrefix(String[] strs) {
      String s=strs[0]; //dance
      if(s.length()==1) return s;
    
        for(int i=1;i<strs.length;i++)
        {    String ss=strs[i]; //dag
             if(ss.length()==0) return "";

               int minLen=Math.min(s.length(),ss.length());
               String t="";
               for(int j=0;j<minLen;j++)
               {      
                      if(ss.charAt(j)==s.charAt(j)) {
                        t=s.substring(0,j+1);
                      }
                    else break;    
                    
               }
               s=t; //update s according for compact the space
               
        }

        return s;
    }
}