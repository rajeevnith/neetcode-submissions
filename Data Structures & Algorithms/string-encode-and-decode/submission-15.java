class Solution {
    
    char[] encoderMap = new char[256];
    char[] decoderMap = new char[256];
    List<Integer> lengthRecord = new ArrayList<>(100);
    
    Solution() {

        List<Character> pool = new ArrayList<>(256);    
        for (int i = 0; i < 256;  i++) {
            pool.add(i, (char) i);
        }
        Collections.shuffle(pool);

        for (int i = 0; i < 256 ; i++) {
            char original = (char) i;
            char mapped = pool.get(i);

            encoderMap[original] = mapped;
            decoderMap[mapped] = original;                    
        }    
    }
    

    public String encode(List<String> strs) {
        String encodedStr = "";
        for (String str: strs) {
            lengthRecord.add(str.length());
            for (Character c: str.toCharArray()) {                
                encodedStr += String.valueOf(encoderMap[c]);
            }
        }
        System.out.println(lengthRecord);
        return encodedStr;
    }

    public List<String> decode(String str) {        
        List<String> strs = new ArrayList<>();
        char[] strChars = str.toCharArray();
        int gc = 0;
        System.out.println(lengthRecord.size());
        for(int i = 0 ; i < lengthRecord.size() ; i++) {
            int subStrLen = lengthRecord.get(i);
            System.out.println("subStrLen:" + subStrLen);
            String subStr = "";
            if (subStrLen == 0) {
                subStr = "";
            } else {
                for (int j = 0 ; j < subStrLen ; j++) {
                    subStr += decoderMap[strChars[gc]];
                    gc++;
                }
                System.out.println("subStr:" + subStr);
            }
            strs.add(subStr);
        }
                
        System.out.println(strs);
        return strs;
    }
}
