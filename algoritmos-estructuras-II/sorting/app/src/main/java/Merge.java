public class Merge extends Sorting
{
    public Merge() {} 
    
    public void sort(Comparable[] a)
    {
        if (a.length <= 1) 
        {
            return;    
        }

        int mid = a.length / 2;
        Comparable[] left = copyRange(a, 0, mid);
        Comparable[] right = copyRange(a, mid, a.length);
        
        sort(left);
        sort(right);

        merge(left, right, a);
        assert isSorted(a);
    }

    private Comparable[] copyRange(Comparable[] a, int from, int to)
    {
        Comparable[] copy = new Comparable[to - from];
        for(int i = 0; i < copy.length; i++)
        {
            copy[i] = a[from + i];
        }
        return copy;
    }

    private void merge(Comparable[] left, Comparable[] right, Comparable[] res)
    {
        assert isSorted(left);
        assert isSorted(right);
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) 
        {
            if (left[i].compareTo(right[j]) <= 0) 
            {
                res[k] = left[i];
                i++;
            } else {
                res[k] = right[j];
                j++;
            }
            k++;
        }

        while (i < left.length) 
        {
            res[k] = left[i];
            j++;
            k++;    
        }

        while (j < right.length) 
        {
            res[k] = right[j];
            j++;
            k++;    
        }

        assert isSorted(res);
    }
}
