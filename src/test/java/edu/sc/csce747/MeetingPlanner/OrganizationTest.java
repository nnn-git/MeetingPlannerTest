package edu.sc.csce747.MeetingPlanner;

import static org.junit.Assert.*;
import org.junit.Test;

public class OrganizationTest {

    @Test
    public void testGetEmployee_valid() throws Exception {
        Organization org = new Organization();
        Person person = org.getEmployee("Greg Gay");
        assertEquals("Greg Gay", person.getName());
    }

    @Test
    public void testGetEmployee_invalid() {
        Organization org = new Organization();
        try {
            org.getEmployee("NotExist");
            fail("Should have thrown Exception");
        } catch (Exception e) {
            assertEquals("Requested employee does not exist", e.getMessage());
        }
    }

    @Test
    public void testGetRoom_valid() throws Exception {
        Organization org = new Organization();
        Room r = org.getRoom("2A01");
        assertEquals("2A01", r.getID());
    }

    @Test
    public void testGetRoom_invalid() {
        Organization org = new Organization();
        try {
            org.getRoom("9999");
            fail("Should have thrown Exception");
        } catch (Exception e) {
            assertEquals("Requested room does not exist", e.getMessage());
        }
    }
}
