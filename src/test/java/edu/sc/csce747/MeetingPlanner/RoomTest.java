package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.ArrayList;

public class RoomTest {

    @Test
    public void testAddMeeting_valid() {
        try {
            Room room = new Room("2A05");
            ArrayList<Person> attendees = new ArrayList<>();
            Meeting meeting = new Meeting(4, 12, 14, 15, attendees, room, "Client call");

            room.addMeeting(meeting);
            assertTrue(room.isBusy(4, 12, 14, 15));
        } catch (TimeConflictException e) {
            fail("Should not throw exception: " + e.getMessage());
        }
    }

    @Test
    public void testAddMeeting_conflict() {
        try {
            Room room = new Room("2A04");
            ArrayList<Person> attendees = new ArrayList<>();
            Meeting m1 = new Meeting(3, 15, 9, 11, attendees, room, "Morning");
            Meeting m2 = new Meeting(3, 15, 10, 12, attendees, room, "Overlap");

            room.addMeeting(m1);
            room.addMeeting(m2);
            fail("Expected conflict exception");
        } catch (TimeConflictException e) {
            assertTrue(e.getMessage().contains("Conflict for room"));
        }
    }
}
