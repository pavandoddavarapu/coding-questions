class Solution {
    public String largestWordCount(String[] messages, String[] senders) {
        HashMap<String,Integer> hm=new HashMap<>();
        int ma=0;
        for(int i=0;i<messages.length;i++){
            hm.put(senders[i],hm.getOrDefault(senders[i],0)+messages[i].split(" ").length);
        }
        String ans="";
        for(Map.Entry<String,Integer> entry: hm.entrySet()){
            if(entry.getValue()>ma){ans=entry.getKey();ma=entry.getValue();}
            else if(entry.getValue()==ma){
                if(entry.getKey().compareTo(ans)>0){
                    ans=entry.getKey();
                }
            }
        }
        return ans;
    }
}