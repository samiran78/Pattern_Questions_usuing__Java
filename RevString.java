public class RevString {
    public static void main(String[] args) {
        //Reverse each word in a string, i/p-> "java is a fun", o/p=> "avaj si a nuf";
        String str = "java is a fun";
//        String res =  reverseString(str);
//        System.out.print(res);
        char[] arr = str.toCharArray();
        int i=0;
        for(int j=0;j<=arr.length;j++){
            //checkpoint
            if(j==arr.length||arr[j]==' '){
                //callingreverse
                reverseString(arr,i,j-1);
                i=j+1; //after java my i should be at 'i' th index
            }
        }
        System.out.print(new String(arr));
    }

    private static void reverseString(char[] arr, int left, int right) {
        while(left<right){
            char temp = arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
    }


}
