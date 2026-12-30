public class Selection extends Sorting
{
    public Selection() {}
    
    public void sort(Comparable[] a)
    {
        int n = a.length;
        for(int i = 0; i < n; i++)
        {
            assert isSorted(a, 0, i-1);
            int min = i;

            for(int j = i+1; j < n; j++)
            {
                if (less(a[j], a[min])) 
                {
                    min = j;    
                }
            }
            exch(a, i, min);
            assert isSorted(a, 0, i);
        }
        assert isSorted(a);
    }
}
