class Solution {
    public List<Integer> findLonely(int[] nums) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int a:nums){
            hm.put(a,hm.getOrDefault(a,0)+1);
        }
        List<Integer> ls=new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry:hm.entrySet()){
            if(entry.getValue()!=1)continue;
            if(!hm.containsKey(entry.getKey()-1) && !hm.containsKey(entry.getKey()+1))ls.add(entry.getKey());
        }
        return ls;
    }
}