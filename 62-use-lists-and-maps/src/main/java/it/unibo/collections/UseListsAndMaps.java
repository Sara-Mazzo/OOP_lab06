package it.unibo.collections;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

/**
 * Example class using {@link List} and {@link Map}.
 *
 */
public final class UseListsAndMaps {

    private UseListsAndMaps() {
    }

    /**
     * @param s
     *            unused
     */
    public static void main(final String... s) {
        /*
         * 1) Create a new ArrayList<Integer>, and populate it with the numbers
         * from 1000 (included) to 2000 (excluded).
         */
        final ArrayList<Integer> arrayDiInteri = new ArrayList<Integer>(); 
        for (int i=1000; i<2000; i++) {
            arrayDiInteri.add(i);
        }

        /*
         * 2) Create a new LinkedList<Integer> and, in a single line of code
         * without using any looping construct (for, while), populate it with
         * the same contents of the list of point 1.
         */
        final LinkedList<Integer> linkedList = new LinkedList<Integer>();
        linkedList.addAll(arrayDiInteri);

        /*
         * 3) Using "set" and "get" and "size" methods, swap the first and last
         * element of the first list. You can not use any "magic number".
         * (Suggestion: use a temporary variable)
         */
        Integer tmp=arrayDiInteri.get(0);
        arrayDiInteri.set(0, arrayDiInteri.getLast());
        arrayDiInteri.set(arrayDiInteri.size()-1, tmp);

        /*
         * 4) Using a single for-each, print the contents of the arraylist.
         */
        for (final Integer i : arrayDiInteri) {
            System.out.println(i);
        }

        /*
         * 5) Measure the performance of inserting new elements in the head of
         * the collection: measure the time required to add 100.000 elements as
         * first element of the collection for both ArrayList and LinkedList,
         * using the previous lists. In order to measure times, use as example
         * TestPerformance.java.
         */
        long time = System.nanoTime();
        for (int i = 1; i <= 100.000; i++) {
            arrayDiInteri.addFirst(i);
        }
        time = System.nanoTime() - time;
        System.out.println("adding 100.00 elements as first of arrayDiInteri costs " + time + "ns");

        /******************************************************************/

        long time2 = System.nanoTime();
        for (int i = 1; i <= 100.000; i++) {
            linkedList.addFirst(i);
        }
        time2 = System.nanoTime() - time2;
        System.out.println("adding 100.00 elements as first of arrayDiInteri costs " + time2 + "ns");

        /*
         * 6) Measure the performance of reading 1000 times an element whose
         * position is in the middle of the collection for both ArrayList and
         * LinkedList, using the collections of point 5. In order to measure
         * times, use as example TestPerformance.java.
         */

        long time3 = System.nanoTime();
        for (int i = 1; i <= 1000; i++) {
            arrayDiInteri.get(arrayDiInteri.size()/2);
        }
        time3 = System.nanoTime() - time3;
        System.out.println("Reading 1000 times the element in the middle of arrayDiInteri costs " + time3 + "ns");

        /***************************************************/

        long time4 = System.nanoTime();
        for (int i = 1; i <= 1000; i++) {
            linkedList.get(linkedList.size()/2);
        }
        time4 = System.nanoTime() - time4;
        System.out.println("Reading 1000 times the element in the middle of linkedList costs " + time4 + "ns");

        /*
         * 7) Build a new Map that associates to each continent's name its
         * population:
         *
         * Africa -> 1,110,635,000
         *
         * Americas -> 972,005,000
         *
         * Antarctica -> 0
         *
         * Asia -> 4,298,723,000
         *
         * Europe -> 742,452,000
         *
         * Oceania -> 38,304,000
         */
        final Map<String,Long> mappa = new HashMap<String,Long>();
        mappa.put("Africa" , 1110635000L);
        mappa.put("Americas", 972005000L);
        mappa.put("Antartica", 0L);
        mappa.put("Asia", 4298723000L);
        mappa.put("Europe", 742452000L);
        mappa.put("Oceania", 38304000L);


        /*
         * 8) Compute the population of the world
         */
        Long worldpopulation=0L;
        for (final Long l : mappa.values()) {
            worldpopulation+=l;
        }
        System.err.println("La popolazione totale è: " +worldpopulation);
    }
}