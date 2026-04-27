class Solution {

    public String encode(List<String> strs) {
  //  String  key="SHAHAN";

          String encoded_string="";
          for(String val:strs)
          {
             encoded_string+=val.length()+"#"+val;
          }
          return encoded_string;
    }

    public List<String> decode(String str) {
      
    
           String  key="SHAHAN";

           ArrayList<String> list = new ArrayList<>();
            if(str.length()<1) {
             
              return list;
            }

         String accumulator="";
         int i=0;
          while(i<str.length())
          {   int j=0;
             
            while((i+j)<str.length()&&str.charAt(i+j)!='#' ) j++;
          
           String str_num = str.substring(i, i + j);
           int len = Integer.parseInt(str_num);


  
               list.add(str.substring(i+j+1,i+len+j+1));

               i=i+j+len+1;
          }

          return list;

    }
}
