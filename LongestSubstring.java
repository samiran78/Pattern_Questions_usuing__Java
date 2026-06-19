public class LongestSubstring {

    public static void main(String[] args) {
        //write longest substring without repetting character -> i/p->"abcabcxy" o/p->"abcxy"
        String s = "abcabcxy";
        int[] seen = new int[256];
        for(int i=0;i<256;i++){
            seen[i]=-1; //initillizing with -1
        }
        int left=0;
        StringBuilder str = new StringBuilder();
        for (int right=0;right<s.length();right++){
            char rch = s.charAt(right);
            if(seen[rch]>=left){
                left=seen[rch]+1;
            }

        }
    }
}
