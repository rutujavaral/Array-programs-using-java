///////////////////////////////////////////////////////////////////////////////
//
//  Function Name : SecondMaximum
//  Description :   Array program to accept n numbers
//                  from user and find the second largest element
//  Input :         Integer Array
//  Output :        Integer
//  Author :        Varal Rutuja Bharat
//  Date :          24/06/2026
//
///////////////////////////////////////////////////////////////////////////////

import java.util.*;

class ArrayX
{
    public int SecondMaximum(int Brr[])
    {
        int i = 0;

        
        int iMax = Integer.MIN_VALUE;
        int iSecondMax = Integer.MIN_VALUE;

        
        for(i = 0; i < Brr.length; i++)
        {
            if(Brr[i] > iMax)
            {
                // Current maximum becomes second maximum
                iSecondMax = iMax;

                // Update maximum
                iMax = Brr[i];
            }

            
            else if((Brr[i] > iSecondMax) && (Brr[i] != iMax))
            {
                iSecondMax = Brr[i];
            }
        }

        return iSecondMax;
    }
}

class SecondMaximumArray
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

        iRet = aobj.SecondMaximum(Arr);

        System.out.println("Second largest element is : " + iRet);
    }
}