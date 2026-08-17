public class Try2 {
    public static void main(String[] args) {
        System.out.println(rec(5));
    }

    public static int rec(int n)
    {
        int t = 1;

        // if(n>0)
        // {
        //     t =  n * rec(--n);
        // }
        // return t;

        return (n>0) ? t = n * rec(--n) : t;
    }
}
