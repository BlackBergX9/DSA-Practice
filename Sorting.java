public class Sorting {
 
    public static void main(String[] args)
    {
        int[] arr = {999,34,56,13,66,39,89,12,73,1,62,67,37,45,48,4,36,46,183,426,578,468,464,357,860,624,457,537,57,347};

        System.out.println();

        // arr = BubbleSort(arr);
        // arr = SelectionSort(arr);
        // arr = InsertionSort(arr);
        // arr = QuickSort(arr);
        arr = MergeSort(arr);

        System.out.println();
        for(int a : arr)
        {
            System.out.print(a+", ");
        }
    }


    public static int[] BubbleSort(int[] arr)
    {
        int x = 0;

        for(int j=arr.length-1 ; j>=0 ; j--)
        {
            for(int i=0 ; i<j ; i++)
            {
                if(arr[i] > arr[i+1])
                {
                    int temp = arr[i];
                    arr[i] = arr[i+1];
                    arr[i+1] = temp;
                }
                x++;
            }
            for(int a : arr)
            {
                System.out.print(a+", ");
            }
            System.out.println();

        }
        System.out.println(x);
        return arr;
    }
    
    public static int[] SelectionSort(int[] arr)
    {
        for (int i = 0; i < arr.length-1; i++) {
            
            int minIndex = i;

            for (int j = i+1; j < arr.length; j++) {
                
                if(arr[j]<arr[minIndex]) minIndex=j;
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;

            for(int a : arr)
            {
                System.out.print(a+", ");
            }
            System.out.println();

        }

        return arr;
    }

    public static int[] InsertionSort(int[] arr)
    {
        for (int i = 1; i < arr.length; i++) {
         
            int key = arr[i];

           /*   // More Steps.. 
           int newIndex=i;

            for (int j = i-1; j>=0; j--) {
                
                if(key<arr[j])
                {
                    arr[j+1] = arr[j];
                    newIndex = j;
                }
                
            }
            arr[newIndex] = key; */


            // Less Steps...
            int j = i-1;

            while (j>=0 && key<arr[j]) {

                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;



            
            for(int a : arr)
            {
                System.out.print(a+", ");
            }
            System.out.println();

        }
        return arr;
    }

    public static int[] QuickSort(int[] arr)
    {
        int low = 0;
        int high = arr.length-1;

        sortByPivot(arr, low, high);
        
        return arr;
    }

    public static int[] MergeSort(int[] arr)
    {

        int left = 0;
        int right = arr.length-1;
        
        SortByMid(arr, left, right);

        return arr;
    }
 
    
    // -----
    
    // static int count = 1;
    private static void sortByPivot(int[] arr, int low, int high)
    {
        if (low<high) {
            
            int i = low-1;
            int pvoit = high;

            for(int j = low ; j<high ; j++)
            {
                if(arr[j]<arr[pvoit])
                {
                    i++;
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
            i++;
            int temp = arr[i];
            arr[i] = arr[pvoit];
            arr[pvoit] = temp;

            sortByPivot(arr, low, i-1);
            sortByPivot(arr, i+1, high);

            // System.out.println(count++);
        }
    }

    private static void SortByMid(int[] arr, int left, int right)
    {
        if(left<right)
        {
            int mid = (left+right)/2;

            SortByMid(arr, left, mid);
            SortByMid(arr, mid+1, right);


            Merge(arr, left, mid, right);
        }


    }

    private static void Merge(int[] arr, int left, int mid, int right) {
        
        int leftSideSize = mid-left+1;
        int rightSideSize = right-mid;

        int[] leftArray = new int[leftSideSize];        
        int[] rightArray = new int[rightSideSize];
        
        
        for(int n = 0; n<leftSideSize ;n++)
        {
            leftArray[n] = arr[left+n];
        }

        for(int n = 0; n<rightSideSize ;n++)
        {
            rightArray[n] = arr[mid+1+n];
        }


        int i = 0;
        int j = 0;
        int k = left;   // for indexing of main array...



        while (i<leftSideSize && j<rightSideSize) {
            
            if(leftArray[i]<=rightArray[j])
            {
                arr[k] = leftArray[i];
                i++;
            }
            else
            {
                arr[k] = rightArray[j];
                j++;
            }
            k++;
        }


        while (i<leftSideSize) {
            arr[k]=leftArray[i];
            i++;
            k++;
        }

        while (j<rightSideSize) {
            arr[k]=rightArray[j];
            j++;
            k++;
        }


    }

}