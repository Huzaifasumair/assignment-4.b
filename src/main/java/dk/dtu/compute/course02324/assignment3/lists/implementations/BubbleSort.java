package dk.dtu.compute.course02324.assignment3.lists.implementations;

import jakarta.validation.constraints.NotNull;
import java.util.Comparator;
import java.util.List;


/**
 * This is implementing a simplistic sorting algorithm based on the
 * Bubble Sort algorithm in a generic way. The actual sorting algorithm
 * is implemented as generic static method.
 */
public class BubbleSort {

    /**
     * Generic method for sorting a list of type Y according to a comparator.
     * The implementation is based on the BubbleSort algorithm, shown
     * in the lectures of the course Advanced Programming (02324) and
     * Project in Software Development (02362), adjusted from arrays to
     * lists and using the comparator instead of direct comparison of
     * integer values.
     *
     * @param comp the comparator
     * @param list the list
     * @param <T>  the type of the list
     */
    public static <T> void sort(@NotNull Comparator<? super T> comp, @NotNull List<T> list) {
        if (comp == null || list == null) {
            throw new IllegalArgumentException("Arguments of the sort function must not be null.");
        }
        boolean swapped;
        int j = list.size();
        do {
            swapped = false;

            // TODO implement BubbleSort here (Assignment 3b) based on the code
            //      from lectures adapted for the use of generic lists and
            //      comparators (the lecture shows it for arrays of integers only.

            for (int i = 0; i < j - 1; i++) {
                T v1 = list.get(i);
                T v2 = list.get(i + 1);

                if (comp.compare(v1, v2) > 0) {
                    list.set(i, v2);
                    list.set(i + 1, v1); // // this overwrites the element at position i with value
                    swapped = true;
                }
            }
            j--;

        } while(swapped);
    }

}
