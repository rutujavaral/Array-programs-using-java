///////////////////////////////////////////////////////////////////////////////
//
//  Function Name : Maximum
//  Description :   Array program to accept n numbers
//                  from user and find the largest element
//  Input :         Integer Array
//  Output :        Integer
//  Author :        Varal Rutuja Bharat
//  Date :          24/06/2026
//
///////////////////////////////////////////////////////////////////////////////

import java.util.*;

class ArrayX
{
    public int Maximum(int Brr[])
    {
        int i = 0, iMax = Brr[0];

        for(i = 1; i < Brr.length; i++)
        {
            if(Brr[i] > iMax)
            {
                iMax = Brr[i];
            }
        }

        return iMax;
    }
}

class MaximumArray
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

        iRet = aobj.Maximum(Arr);

        System.out.println("Largest element is : " + iRet);
    }
}