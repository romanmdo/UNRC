public class Quick extends Sorting 
{
    public Quick() {}    

    public void sort(Comparable[] a)
    {
        sort(a, 0, a.length - 1);
        assert isSorted(a);
    }

    private void sort(Comparable[] a, int p, int r)
    {
        if (p < r)
        {
            int q = partition(a, p, r);
            sort(a, p, q-1);
            sort(a, q+1, r);
            assert isSorted(a, p, r);    
        }
    }

    private int partition(Comparable[] a, int p, int r)
    {
        Comparable x = a[r];
        int i = p - 1;
        for(int j = p; j < r; j++)
        {
            i++;
            exch(a, i, j);
        }
        exch(a, i+1, r);
        return i+1;
    }
}
