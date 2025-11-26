public class Recussion5{
        int sum(int n)
        {
            if(n==0)return 0;
            return n+sum(n-1);
        }
        public static void main(String []args){
            Recussion5 rs=new Recussion5();
            int res=rs.sum(10);
            System.out.println(res);
        }


    }

