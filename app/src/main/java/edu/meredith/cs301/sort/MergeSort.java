package edu.meredith.cs301.sort;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Mergesort for Java Lists.
 */
public class MergeSort {

    /**
     * Sort List in place using the merge sort algorithnm.
     * @param <T> Type of elements being sorted
     * @param list The list of items to sort
     * @param c A comparator which defines ordering criteria
     * 
     * less than or equal to 0 to take from left list
     */
    public static <T> void sort(List<T> list, Comparator<? super T> c)
    {
        // DONE: Implemented the sort for a Java Collections List.
        //       You can use DSAJ Code Fragments 12.1.1 and 12.1.2 for guidance.
        int n = list.size();
        if (n < 2) return;                              
        // Divide the list in half
        int mid = n/2;
        List<T> l1 = new ArrayList<>(list.subList(0, mid)); // make copy of first half
        List<T> l2 = new ArrayList<>(list.subList(mid, (list.size()))); // make copy of second half
        // conquer (with recursion)
        sort(l1, c);                            // sort copy of first half
        sort(l2, c);                            // sort copy of second half
        // merge results
        merge(l1, l2, list, c); 
    }

    public static <T> void merge(List<T> l1, List<T> l2, List<T> merL, Comparator<? super T> comp) 
    {
        int i = 0, j = 0;
        while (i + j < merL.size()) 
        {
            if (j == l2.size() || (i < l1.size() && comp.compare(l1.get(i), l2.get(j)) <= 0))
            {
                merL.set((i + j), l1.get(i)); // copy ith element of list 1(l1) and increment i
                i++;              
            }    
            else
            {
                merL.set((i + j), l2.get(j)); // copy jth element of list 2(l2) and increment j
                j++;
            }            
        }
    }
}
