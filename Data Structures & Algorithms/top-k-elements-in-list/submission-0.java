class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
         PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> map.get(a) - map.get(b)
        );

        for(int n: nums)
        {
          map.put(n,map.getOrDefault(n,0)+1);
        }

        for(int i:map.keySet())
        {
          pq.add(i);
          if(pq.size()>k)pq.poll();

        }
        int[] res = new int[pq.size()];
int i = 0;

for (int num : pq) {
    res[i++] = num;
}

return res;

      
    }
}
