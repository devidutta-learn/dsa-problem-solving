class Solution {
    public boolean isAnagram(String str, String t) {
     if(str.length()!=t.length()) return false;
     Map <Character,Integer> s =new HashMap<>();
     for(int i=0;i<str.length();i++){
        char key=str.charAt(i);
        int value=s.getOrDefault(key,0);
        s.put(key,value+1);
        // if(s.get(key)){
        //     s.put(key,s.get(key)+1);
        // }
        } 
       
        for(int i=0;i<t.length();i++){  
            char key=t.charAt(i);
            if(!s.containsKey(key)) return false;
            else {
                int value=s.get(key);
                if (value==1) s.remove(key);
                else{
                    s.put(key,value-1);
                }
            }
        }
        return true;
    }
}