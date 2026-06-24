///////////////////////////////////////////////////////////////////////////////
//
//  Function Name : SumArray
//  Description :   Array program to accept n numbers
//                  from user and find addition of elements
//  Input :         integer
//  Output :        integer
//  Author :        Varal Rutuja Bharat
//  Date :          24/6/2026
//
///////////////////////////////////////////////////////////////////////////////

import java.util.*;

class ArrayX
{
    public int SumArray(int Brr[])
    {
        int i = 0, iSum = 0;

        for(i = 0; i < Brr.length; i++)
        {
            iSum = iSum + Brr[i];
        }

        return iSum;
    }
}

class SumArray
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int iSize = 0, i = 0, iRet = 0;

        System.out.println("Enter the size of array : ");
        iSize = sobj.nextInt();

        int Arr[] = new int[iSize];

        System.out.println("Enter the elements : ");

        for(i = 0; i < Arr.length; i++)
        {
            Arr[i] = sobj.nextInt();
        }

        ArrayX aobj = new ArrayX();

        iRet = aobj.SumArray(Arr);

        System.out.println("The addition of elements is : " + iRet);
    }
}