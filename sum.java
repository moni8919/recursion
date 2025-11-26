class sum{
public static void main(String[]args){
int num=427;
int sum=0; 
int prod=1;
int count=0;
int rev=0;
while(num!=0){
    int ld=num%10;
    sum=sum+ld;
    prod=prod*ld;
    rev=rev*10+ld;
    sum=num/10;
}
  System.out.println("sum of the digits:"+sum);
}
}
