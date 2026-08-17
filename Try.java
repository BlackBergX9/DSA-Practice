public class Try {

    public static int[] arr1 = {10, 20, 30, 50, 60, 70, 80, 90, 100};

    public static void main(String[] args) {


        arr1=insertValueFast(3, 40, arr1);
        for(int n : arr1)
        {
            System.out.print(n+" ");
        }
        System.out.println();
        arr1=insertValueSlow(4, 99, arr1);
        for(int n : arr1)
        {
            System.out.print(n+" ");
        }
    }

    public static int[] insertValueFast(int index, int value, int[] array)
    {
        int arraySize = array.length;
        int[] ar = new int[arraySize + 1];
        for(int i=0 ; i<index ; i++)
        {
            ar[i] = array[i];
        }
        ar[index] = value;
        for(int i = index ; i<arraySize ; i++)
        {
            ar[i+1] = array[i];
        }
        return ar;
    }

    public static int[] insertValueSlow(int index, int value, int[] array)
    {
        int arraySize = array.length;
        int[] ar = new int[arraySize + 1];

        for(int i=0; i<arraySize; i++)
        {
            ar[i] = array[i];
        }
        for(int i=arraySize-1 ; i>=index; i--)
        {
            ar[i+1] = ar[i];
        }
        ar[index] = value;

        return ar;
    }
}