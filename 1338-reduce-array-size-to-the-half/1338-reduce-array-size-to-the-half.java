class Solution {
    public class pair{
        int val;
        int count;
        pair(int val,int count){
            this.val=val;
            this.count=count;
        }
    }
    public int minSetSize(int[] ar) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        int z=0;
        for(int a:ar){hm.put(a,hm.getOrDefault(a,0)+1);if(hm.get(a)==1)z++;}
        pair arr[]=new pair[z];
        int f=0;
        for(Map.Entry<Integer,Integer> entry:hm.entrySet()){
            arr[f++]=new pair(entry.getKey(),entry.getValue());
        }
        Arrays.sort(arr,(b,a)->{return a.count-b.count;});
        int s=ar.length;
        int ans=0;
        int i=0;
        while(s>ar.length/2){
            s=s-arr[i].count;
            ans++;
            i++;
        }
        return ans;
    }
}