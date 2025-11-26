class Recussion{
        int fact(int n)
        {
            if(n==0)return 1;
            return n*fact(n-1);
        }
        public static void main(String []args){
            Recussion rs =new Recussion();
            int res=rs.fact(5);
                  System.out.println(res);
        }


    }


