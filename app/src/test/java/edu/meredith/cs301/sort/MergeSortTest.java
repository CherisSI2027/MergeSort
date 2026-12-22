package edu.meredith.cs301.sort;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.MonthDay;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import edu.meredith.cs301.sort.AcademicEvent.Semester;

public class MergeSortTest {
    Random randomizer;

    String[] namesToSort = { "Starbucks", "Chipotle", "Bojangles", "Brueggers", "Jamba Juice"};
    List<String> unsortedStrings;

    List<AcademicEvent> unsortedEvents = new ArrayList<>();
    
    @BeforeEach
    public void setup() {
        this.randomizer = new Random(0x55D6B7); // arbitrary number

        this.unsortedStrings = Arrays.asList(namesToSort);
        Collections.shuffle(this.unsortedStrings, randomizer);

        List<AcademicEvent> events_22_23 =  List.of(
            new AcademicEvent(2022, Semester.FALL, "Classes Begin", MonthDay.of(8, 24)),
            new AcademicEvent(2022, Semester.FALL, "Recess First", MonthDay.of(10, 8)),
            new AcademicEvent(2022, Semester.FALL, "Recess Last", MonthDay.of(10, 10)),
            new AcademicEvent(2022, Semester.FALL, "Last Day of classes", MonthDay.of(12, 7)),
            new AcademicEvent(2023, Semester.SPRING, "Classes Begin", MonthDay.of(1, 11)),
            new AcademicEvent(2023, Semester.SPRING, "Recess First", MonthDay.of(3, 13)),
            new AcademicEvent(2023, Semester.SPRING, "Recess Last", MonthDay.of(3, 19)),
            new AcademicEvent(2023, Semester.SPRING, "Last Day of classes", MonthDay.of(4, 28))
        );
        this.unsortedEvents.addAll(events_22_23);
        Collections.shuffle(this.unsortedEvents, randomizer);

    }

    @AfterEach
    public void cleanup() {
        this.unsortedStrings = null;
        this.unsortedEvents = null;
    }

    @Test
    public void mergeSortStrings() {
        Comparator<String> alphabetic = Comparator.naturalOrder();

        System.out.println("=== Unsorted strings ===");
        unsortedStrings.forEach(System.out::println);
        System.out.println();

        List<String> workingList = new ArrayList<>(unsortedStrings);
        MergeSort.sort(workingList, alphabetic);

        System.out.println("=== Sorted strings ===");
        workingList.forEach(System.out::println);  // Print sorted strings - one per line.
        System.out.println();

        /* Spot checks. */
        assertEquals("Bojangles", workingList.get(0));
        assertEquals("Starbucks", workingList.get(workingList.size()-1));

        /* Check that the whole list is really sorted. */
        String prev = null;
        for (String s : workingList) {
            if (prev!=null) {
                assertTrue(alphabetic.compare(prev,s)<=0);
            }
            prev = s;
        }

        /* A list copied from an already sorted list should be equals after another sort. */
        List<String> list2 = new ArrayList<>(workingList);
        MergeSort.sort(list2, alphabetic);
        assertTrue(list2.equals(workingList));
    }

    @Test
    public void mergeSortEvents() {
        Comparator<AcademicEvent> ascendingDate = new AcademicEvent.AscendingDateComparator();

        System.out.println("=== Unsorted events ===");
        unsortedEvents.forEach(System.out::println);
        System.out.println();

        // DONE: implemented this test in a similar manner to the above test of strings.
        List<AcademicEvent> workingList = new ArrayList<>(unsortedEvents);
        MergeSort.sort(workingList, ascendingDate);

        System.out.println("=== Sorted events ===");
        workingList.forEach(System.out::println);  // Print sorted events - one per line.
        System.out.println();

        /* Spot checks. */
        assertEquals("Classes Begin", workingList.get(0).getName());
        assertEquals("Last Day of classes", workingList.get(workingList.size()-1).getName());

        /* Check that the whole list is really sorted. */
        AcademicEvent prev = null;
        for (AcademicEvent aE : workingList) {
            if (prev!=null) {
                assertTrue(ascendingDate.compare(prev,aE)<=0);
            }
            prev = aE;
        }

        /* A list copied from an already sorted list should be equals after another sort. */
        List<AcademicEvent> list2 = new ArrayList<>(workingList);
        MergeSort.sort(list2, ascendingDate);
        assertTrue(list2.equals(workingList));

    }


}
