import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

/**
 * The test class SortingTest.
 */
public class SortingTest
{
   
    @Test
    public void test1()
    {
        Integer [] arr = new Integer [] {3,2,1};
        Integer [] expected = new Integer [] {1,2,3};        
        Sorting s = new Insertion();
        s.sort(arr);
        assertTrue(Arrays.equals(arr, expected));
        assertTrue(s.isSorted(arr));
    }
    
    @Test
    public void test2()
    {
        Integer [] arr = new Integer [] {2,3,1,5,6,9,6,3};
        Integer [] expected = new Integer [] {1,2,3,3,5,6,6,9};
        Sorting s = new Insertion();
        s.sort(arr);
        assertTrue(Arrays.equals(arr, expected));
        assertTrue(s.isSorted(arr));
    }
    
    @Test
    public void test3()
    {
        Character [] arr = new Character [] {'S','O','R','T','E','X','A','M','P','L','E'};
        Character [] expected = new Character [] {'A','E','E','L','M','O','P','R','S','T','X'};        
        Sorting s = new Insertion();
        s.sort(arr);
        assertTrue(Arrays.equals(arr, expected));
        assertTrue(s.isSorted(arr));
    }    
}