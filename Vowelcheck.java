public class Vowelcheck {
    public static void main(String[] args) {
        String s = "cheese";
        String res = modify(s);
        System.out.print(res); //i should print now eesechay"
    }

    private static String modify(String s) {
        //find first vowel//move all consonant bfore tge vowel to end and add "ay" at end
        //so here output should be ->"eesechay"
        //first check for vowel-
        int n = s.length();
        String data = "ay";
        String str = "";
        String remaining="";
        for(int i=0;i<n;i++){
            if(i>0){
                //to avoid exception outofbound
                if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                    //we have to stop then and collect the substring
                    str=substringmethod(s,0,i);
                    //take the reamining full
                    remaining=s.substring(i,n);
//                    //after that break no need to run loop
//                    break;
                }
            }
        }
        String res = remaining+str+data;
        return res;
    }

    private static String substringmethod(String s, int i, int i1) {
        String rrr = s.substring(0,i1);
        return  rrr;
    }
}
