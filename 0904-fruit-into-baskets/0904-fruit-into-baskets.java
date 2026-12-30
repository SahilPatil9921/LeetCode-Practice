class Solution {
    public int totalFruit(int[] fruits) {
        int l=0;
        int r=0;
        int maxLen=0;
        HashMap<Integer,Integer> map=new LinkedHashMap<>();
        while(r<fruits.length)
        {   

                map.put(fruits[r],map.getOrDefault(fruits[r],0)+1);
            
             while(map.size()>2)
             {
                l++;
                map.put(fruits[l-1],map.get(fruits[l-1])-1);
                if(map.get(fruits[l-1])==0)
                map.remove(fruits[l-1]);
             }
           
           maxLen=Math.max(maxLen,r-l+1);
           r++;
        }
        return maxLen;
    }
}