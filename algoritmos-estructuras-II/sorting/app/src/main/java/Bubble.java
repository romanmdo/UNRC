public class Bubble extends Sorting {
    public Bubble() { }

    public void sort(Comparable[] a)
    {
        int n = a.length;
        for(int i = 0; i < n; i++)
        {
            int exchanges = 0;

            for(int j = n-1; j > i; j--)
            {
                if(less(a[j], a[j-1]))
                {
                    exch(a, j, j-1);
                    exchanges++;
                }
            }
            assert isSorted(a, 0, i);
            if (exchanges == 0) 
            {
                break;    
            }
        }
        assert isSorted(a);
    }
}
