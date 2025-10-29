package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.ArrayList;

public class MeetingTest {

    @Test
    public void testToString_containsDescriptionAndRoom() {
        ArrayList<Person> attendees = new ArrayList<>();
        attendees.add(new Person("Greg"));
        Room room = new Room("2A01");
        Meeting meeting = new Meeting(3, 15, 9, 10, attendees, room, "Project Meeting");

        String output = meeting.toString();
        assertTrue(output.contains("Project Meeting"));
        assertTrue(output.contains("2A01"));
        assertTrue(output.contains("Greg"));
    }

    @Test
    public void testSetAndGetMethods() {
        Meeting m = new Meeting();
        m.setMonth(5);
        m.setDay(20);
        m.setStartTime(10);
        m.setEndTime(12);
        m.setDescription("Review");

        assertEquals(5, m.getMonth());
        assertEquals(20, m.getDay());
        assertEquals(10, m.getStartTime());
        assertEquals(12, m.getEndTime());
        assertEquals("Review", m.getDescription());
    }
}
