class Solution {
    public String largestWordCount(String[] messages, String[] senders) {
        HashMap<String,Integer> hm=new HashMap<>();
        int ma=0;
        for(int i=0;i<messages.length;i++){
            int spaces = 0;
            String msg = messages[i];
            for (int j = 0; j < msg.length(); j++) {
                   if (msg.charAt(j) == ' ') {
                   spaces++;
                 }
            }
        int wordCount = spaces + 1;
        hm.put(senders[i], hm.getOrDefault(senders[i], 0) + wordCount);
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