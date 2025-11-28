public class CommonPrefix {

    public static String longestCommonPrefix(String[] words) {

        if (words == null || words.length == 0) return "";


        String f_word=words[0];
        StringBuilder same = new StringBuilder("");
        char char_to_compare;

        for(int i=0;i<f_word.length();i++){
            char_to_compare=f_word.charAt(i);

           for(int j=1;j<words.length;j++){
           if(i >= words[j].length() || words[j].charAt(i) != char_to_compare){
               return same.toString();
           }
           }
           same.append(f_word.charAt(i));
       }
        return same.toString();

    }

    public static void main(String[] args) {
        System.out.println(longestCommonPrefix(new String[]{"flow", "flower", "flight"}));
        System.out.println(longestCommonPrefix(new String[]{"dog", "racecar", "car"}));
    }
}
