class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        Map<Character, Integer> map = new HashMap<>();
        
        for(int i=0; i<26; i++) {
            map.put(order.charAt(i), i);
        }

        for(int i=0; i<words.length-1; i++) {
            int minLen = Math.min(words[i].length(), words[i+1].length());
            int j = 0;
            while(j<minLen) {
                if(map.get(words[i].charAt(j)) > map.get(words[i+1].charAt(j))) {
                    return false;
                }
                if(map.get(words[i].charAt(j)) < map.get(words[i+1].charAt(j))) {
                    break;
                }
                j++;
                if(j==minLen && (words[i].length()>words[i+1].length())) {
                    return false;
                }
            }
        }

        return true;
        
    }
}