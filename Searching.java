public class Searching
{
    public static void main(String[] args)
    {
        int[] arr = {12,34,56,87,193,234,325};

        int search = 87;

        // System.out.println( LinearSearch(arr, search) );
        // System.out.println( BinarySearch(arr, search) );
        System.out.println( RecursiveBinarySearch(arr, search, 0, arr.length-1) );
    }

    // ************ For Sorted Methods only ************

    public static int LinearSearch(int[] arr, int target)
    {
        for(int i = 0;i < arr.length;i++)
        {
            if(arr[i] == target)
            {
                return i;   // Index of Targeted value.
            }
        }

        return -1; // value not found.
    }

    public static int BinarySearch(int[] arr, int target)
    {
        int leftIndex = 0;
        int rightIndex = arr.length-1;

        while (leftIndex<=rightIndex) {
            
            int midIndex = (leftIndex+rightIndex)/2;

            if(arr[midIndex]==target)
                return midIndex;
            else 
                if(target<midIndex) 
                    rightIndex = midIndex-1;
                else
                    leftIndex = midIndex+1;
        }

        return -1;
    }

    public static int RecursiveBinarySearch(int[] arr, int target, int leftIndex, int rightIndex)
    {

        int midIndex = (leftIndex+rightIndex)/2;

        if(leftIndex<=rightIndex)
        {
            if(arr[midIndex]==target)
                return midIndex;
            else if(target<midIndex) 
                return RecursiveBinarySearch(arr, target, leftIndex, midIndex-1);
            else if (target>midIndex)
                return RecursiveBinarySearch(arr, target, midIndex+1, rightIndex);
        }


        return -1;
    }
}