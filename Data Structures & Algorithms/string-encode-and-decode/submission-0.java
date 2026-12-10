class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
       for (int i = 0;i < strs.size(); i++) {
        sb.append(strs.get(i).length());
        sb.append("#");
        sb.append(strs.get(i));
        }
        String god= sb.toString();
        return god ;
        }

         public List<String> decode(String str) {
        ArrayList<String> dec = new ArrayList<String>();
        int i = 0;
        while (i<str.length()){
            int delimiter = str.indexOf("#", i);
            int jo=Integer.parseInt(str.substring(i, delimiter));
            int start=delimiter + 1;
            int end =delimiter + 1 + jo;
            String decd =str.substring(start,end);
            dec.add(decd);
              i  =delimiter + 1 + jo;
            


        }return dec;

    }
}
