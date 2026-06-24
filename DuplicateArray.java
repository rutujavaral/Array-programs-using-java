///////////////////////////////////////////////////////////////////////////////
//
//  Function Name : DisplayDuplicate
//  Description :   Array program to accept n numbers
//                  from user and display duplicate elements
//  Input :         Integer Array
//  Output :        Integer
//  Author :        Varal Rutuja Bharat
//  Date :          24/06/2026
//
///////////////////////////////////////////////////////////////////////////////

import java.util.*;

class ArrayX
{
    public void DisplayDuplicate(int Brr[])
    {
        int i = 0, j = 0;

        System.out.println("Duplicate elements are : ");

        for(i = 0; i < Brr.length; i++)
        {
            for(j = i + 1; j < Brr.length; j++)
            {
                if(Brr[i] == Brr[j])
                {
                    System.out.println(Brr[i]);
                    break;
                }
            }
        }
    }
}

class DuplicateArray
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int iSize = 0, i = 0;

        System.out.println("Enter the size of array : ");
        iSize = sobj.nextInt();

        int Arr[] = new int[iSize];

        System.out.println("Enter the elements : ");

        for(i = 0; i < Arr.length; i++)
        {
            Arr[i] = sobj.nextInt();
        }

        ArrayX aobj = new ArrayX();

        aobj.DisplayDuplicate(Arr);
    }
}