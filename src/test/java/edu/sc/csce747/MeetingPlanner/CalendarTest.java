package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import org.junit.Test;

public class CalendarTest {

    @Test
    public void testAddMeeting_holiday() {
        Calendar calendar = new Calendar();
        try {
            Meeting midsommar = new Meeting(6, 26, "Midsommar");
            calendar.addMeeting(midsommar);
            boolean added = calendar.isBusy(6, 26, 0, 23);
            assertTrue("Midsommar should be marked as busy on the calendar", added);
        } catch (TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }

    @Test
    public void testAddMeeting_conflict() {
    Calendar calendar = new Calendar();
    try {
        Meeting m1 = new Meeting(3, 10, 9, 11);
        m1.setDescription("First meeting");
        Meeting m2 = new Meeting(3, 10, 10, 12);
        m2.setDescription("Second meeting");

        calendar.addMeeting(m1);
        calendar.addMeeting(m2);
        fail("Should have thrown TimeConflictException");
    } catch (TimeConflictException e) {
        assertTrue(e.getMessage().contains("Overlap"));
    }
}

    @Test
    public void testCheckTimes_invalidDay() {
        try {
            Calendar.checkTimes(5, 35, 9, 10);
            fail("Expected TimeConflictException for invalid day");
        } catch (TimeConflictException e) {
            assertEquals("Day does not exist.", e.getMessage());
        }
    }

    @Test
    public void testCheckTimes_invalidMonth() {
        try {
            Calendar.checkTimes(13, 10, 9, 10);
            fail("Expected TimeConflictException for invalid month");
        } catch (TimeConflictException e) {
            assertEquals("Month does not exist.", e.getMessage());
        }
    }

    @Test
    public void testCheckTimes_startAfterEnd() {
        try {
            Calendar.checkTimes(4, 20, 15, 12);
            fail("Expected exception for start >= end");
        } catch (TimeConflictException e) {
            assertEquals("Meeting starts before it ends.", e.getMessage());
        }
    }
}
