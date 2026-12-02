class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        HashMap<Character,Character> hm1=new HashMap<>();
        int x1=0;
        char ch1[]=pattern.toCharArray();
            for(int j=0;j<pattern.length();j++){
                if(hm1.containsKey(ch1[j])){
                    ch1[j]=hm1.get(ch1[j]);
                }
                else{
                    hm1.put(ch1[j],(char)(((int)'a')+x1));
                    x1++;
                    ch1[j]=hm1.get(ch1[j]);
                }
            }
        pattern=new String(ch1);
        List<String> ans=new ArrayList<>();
        for(int i=0;i<words.length;i++){
            char ch[]=words[i].toCharArray();
            int x=0;
            
            HashMap<Character,Character> hm=new HashMap<>();
            for(int j=0;j<ch.length;j++){
                if(hm.containsKey(ch[j])){
                    ch[j]=hm.get(ch[j]);
                }
                else{
                    hm.put(ch[j],(char)(((int)'a')+x));
                    x++;
                    ch[j]=hm.get(ch[j]);
                }
            }
            String st=new String(ch);
            if(st.equals(pattern))ans.add(words[i]);
        }
        return ans;

    }
}