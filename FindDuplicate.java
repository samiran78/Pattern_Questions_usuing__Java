public class FindDuplicate {
    //Find all duplicate characters in a string - return the all the duplicate characters in a string
    public static void main(String[] args) {
        String str = "programming";
        String res = findDuplicateChar(str);
        System.out.print(res);
    }

    private static String findDuplicateChar(String str) {
        int[] freq = new int[256];
        StringBuilder res = new StringBuilder();
        for(int i=0;i<str.length();i++){
            freq[str.charAt(i)]++;
        }
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(freq[ch]>1){
                res.append(ch).append("");
                freq[ch]=0;
            }
        }
        return res.toString();
    }
}
