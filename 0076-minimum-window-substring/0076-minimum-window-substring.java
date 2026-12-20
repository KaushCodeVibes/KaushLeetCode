class Solution {
    public String minWindow(String s, String t) {

     HashMap<Character, Integer> h1 = new HashMap<>(); // t 
     HashMap<Character, Integer> h2 = new HashMap<>(); // s

     int start=0;
     int low=0;
     int res=Integer.MAX_VALUE;

     // Traversing String t in h1;

     for(int i=0; i<t.length(); i++){
        char c = t.charAt(i);
        h1.put(c, h1.getOrDefault(c,0)+1);
     }

           int required=h1.size();
           int formed=0;
     //Traversing String s in h2   
     for(int high=0; high<s.length(); high++){



         char ch = s.charAt(high);
         h2.put(ch, h2.getOrDefault(ch,0)+1);

            //Formed: Tells, all Element of h1 are in h2
           if(h1.containsKey(ch) && 
              h1.get(ch).intValue()==h2.get(ch).intValue()){
                formed++;
              }
            //Shrink: When con  dition are Correct
            //Our current window contains all required characters with sufficient frequencies.
            
            while(formed==required){
                int winLen = high - low + 1;
                if (winLen < res) {
                  res = winLen;
                  start = low;
                }
             
                char leftChar=s.charAt(low);
                h2.put(leftChar, h2.get(leftChar)-1);

                if(h1.containsKey(leftChar) &&
                    h1.get(leftChar)>h2.get(leftChar)){
                    formed--;
                }
                low++;
            }

       } 
       return res==Integer.MAX_VALUE ? "": s.substring(start,start+res);

    }
}