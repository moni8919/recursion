import java.util.*;
class fibanacci{
    public static void main(String[]args){
        int a=0,b=1,c;
        while(a<=50){
            int temp=0;
            System.out.print(a+" ");
            temp=a+b;
            a=b;
            b=temp;
        
        }
    }
}