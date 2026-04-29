class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] left_arr=new int[nums.length];
        int [] right_arr=new int[nums.length];
         int rightP=1;
         int leftP=1;


int countZero=0;
        for(int i=0;i<nums.length;i++)
        {
          if(nums[i]==0) countZero++;
          rightP*=nums[i];
          leftP*=nums[nums.length-1-i];

          right_arr[i]=rightP;
          left_arr[nums.length-1-i]=leftP;
        }

        // now i have to array left construuct the solution
        int [] res = new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
          if(i==0)
          {
            res[i]=left_arr[i+1];
            continue;
          }
          else if(i==nums.length-1){
             res[i]=right_arr[i-1];
             
          }
          else
          res[i]=right_arr[i-1]*left_arr[i+1];
        }

      return  res;
    }

}  
