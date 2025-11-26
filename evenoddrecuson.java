//blic class evenoddrecuson {
  //public static void main(String[]args){
    //  System.out.println(number (3));
   //
    //lic static boolean number(int num){
      //if(num%2==0){
        //  return true;
        //}
       //else{
       //             return false;
       //}
  //}
    
//}
public  class evenoddrecuson{
    public static void main(String[]args){
        System.out.println(isEven(5));
        System.out.println(isOdd(8));
    }
    public static boolean isEven(int n){
        if(n==0){
            return true;

        }
        return isOdd(n-1);
    }
    public static boolean isOdd(int n){
        if(n==0){
            return false;

        }
        return isEven(n-1);
    }

}
