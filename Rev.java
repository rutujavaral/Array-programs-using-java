class Logic
{
    void reverseNumber(int n)
    {
        int iCnt=0;
        

     while(n>0)
     {
        iCnt=n%10;
        System.out.print(iCnt);
        n=n/10;
     }

      System.out.println("");  
    }
}
class Rev
{
    public static void main(String A[])
    {
        Logic obj=new Logic();
        obj.reverseNumber(1234);
    }
}