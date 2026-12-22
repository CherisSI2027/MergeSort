package edu.meredith.cs301.sort;

import java.time.MonthDay;
import java.util.Comparator;

/**
 * Class representing an event on the academic calendar.
 *  Events should have unique names within a semester.
 */
public class AcademicEvent {

    /**
     * A comparator based on the chronological order of events.
     */
    public static class AscendingDateComparator implements Comparator<AcademicEvent> {

        @Override
        public int compare(AcademicEvent o1, AcademicEvent o2) 
        {
            // DONE: Implemented the comparison.
            if (o1.year < o2.year)
                return -1;
            else if  (o1.year > o2.year)
                return 1;
            else
                return o1.date.compareTo((o2.date));
        }
    }

    /*
     * The three possible semesters in a year.
     */
    public enum Semester {
        SPRING,
        SUMMER,
        FALL,
    };
    private int year;
    private Semester semester;
    private String name;
    private MonthDay date;

    /**
     * A single entry on the academic calendar.
     * @param year The calendar year
     * @param semester Semester name
     * @param name A name that uniquely describes and identifies the event within a semester
     * @param date Actual month and day of the event in that calendar year.
     */
    public AcademicEvent(int year, Semester semester, String name, MonthDay date) {
        this.year = year;
        this.semester = semester;
        this.name = name;
        this.date = date;
    }

    /**
     * Get calendar year of this event
     * @return year
     */
    public int getYear() {
        return year;
    }

    /**
     * Obtains the semester of the event.
     * @return id of semester
     */

    public Semester getSemester() {
        return semester;
    }

    /**
     * Get a name that uniquely describes and identifies the event within a semester.
     * @return event name
     */
    public String getName() {
        return name;
    }

    /**
     * Obtains the actual month and day of the event in that calendar year.
     * @return event month and day
     */
    public MonthDay getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "AcademicEvent [year=" + year + ", semester=" + semester + ", name=" + name + "]";
    }

    @Override
    /**
     * Hashes on the same fields as equality - so that differences in dates
     *    for the same event in different calendars (hash tables) can be reconciled.
     */
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + year;
        result = prime * result + ((semester == null) ? 0 : semester.hashCode());
        result = prime * result + ((name == null) ? 0 : name.toLowerCase().hashCode());
        return result;
    }

    /**
     * Equal events are ones that have the same name, year and semester.
     * If two such equal events have different dates, then it shows a need
     *   to reconcile the date rather recording two events on different days.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        AcademicEvent other = (AcademicEvent) obj;
        if (year != other.year)
            return false;
        if (semester != other.semester)
            return false;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equalsIgnoreCase(other.name))
            return false;
        return true;
    }
    
}
