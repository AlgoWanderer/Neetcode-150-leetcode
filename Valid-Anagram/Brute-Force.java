class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        for(int i = 0; i < s.length(); i ++){
            int countS = 0;
            int countT = 0;
            for(int j = 0; j < s.length(); j++){
                if(s.charAt(j) == s.charAt(i)){
                    countS++;
                }
            }
            for(int j = 0; j < t.length() ; j++){
                if(s.charAt(i) == t.charAt(j)){
                    countT++;
                }
            }
            if(countS != countT){
                return false;
            }
        }
        return true;

    }
}

//Should be of the same length
//Should be at any point
