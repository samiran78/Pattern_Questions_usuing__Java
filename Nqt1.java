public class Nqt1 {
    public static void main(String[] args) {
        int arr[]={8,12,25,16,17,20,21,17,8,19,42,11,12,13,41,10,12,20,41,8,9,10,11,12,20};
        int k = 20;//targeted-order-delivery-time
        res(arr,k);
    }
    //method res -> should be , its like food delibery order times u have to return the total number of
    //times when orders <=k , k=target oder delivery time, last index of the eligible time
    // and longest consecutive streak day length ---print all these
    private static void res(int[] arr,int k) {
      int n = arr.length;
      int longeststreak=0;
      int lastIndex=0;
      int res=0;
      for(int i=0;i<n;i++){
          if(arr[i]<=k){
              res++;
          }
          if(i>0){
              if(arr[i]<=k&&arr[i-1]<=k){
                  longeststreak=Math.max(longeststreak,(i-(i-1)+1));
              }
          }
      }
      for(int i=n-1;i>=0;i--){
          if(arr[i]<=k){
              lastIndex=i;
              break;
          }
      }
      System.out.println("longest streak : "+ longeststreak);
      System.out.println("last-Index : "+lastIndex);
      System.out.println("totalPossibleOrders : "+res);
    }
}
