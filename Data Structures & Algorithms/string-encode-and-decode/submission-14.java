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

  // Step 2: actual string extract karo
    int start = i + j + 1;          // '#' ke baad
    int end = start + len;          // correct end
  
               list.add(str.substring(start,end));

                 // Step 3: move pointer
    i = end;
            }

          return list;

    }
}
