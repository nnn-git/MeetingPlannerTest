package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.ArrayList;

public class PersonTest {

    @Test
    public void testAddMeeting_valid() {
        try {
            Person person = new Person("John");
            Room room = new Room("2A02");
            ArrayList<Person> attendees = new ArrayList<>();
            attendees.add(person);
            Meeting meeting = new Meeting(5, 22, 10, 11, attendees, room, "Sync");

            person.addMeeting(meeting);
            assertTrue(person.isBusy(5, 22, 10, 11));
        } catch (TimeConflictException e) {
            fail("No exception expected: " + e.getMessage());
        }
    }

    @Test
    public void testAddMeeting_conflict() {
        try {
            Person person = new Person("John");
            Room room = new Room("2A03");
            ArrayList<Person> attendees = new ArrayList<>();
            attendees.add(person);

            Meeting m1 = new Meeting(3, 10, 9, 11, attendees, room, "First");
            Meeting m2 = new Meeting(3, 10, 10, 12, attendees, room, "Overlap");

            person.addMeeting(m1);
            person.addMeeting(m2);
            fail("Expected conflict exception");
        } catch (TimeConflictException e) {
            assertTrue(e.getMessage().contains("Conflict for attendee"));
        }
    }
}
