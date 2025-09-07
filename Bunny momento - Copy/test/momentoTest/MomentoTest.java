
package momentoTest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalTime;
import java.util.ArrayList;
import bunny.momento.User;
import bunny.momento.RegisteredUser;
import bunny.momento.Schedule;

public class MomentoTest 
{
    
     @Test
    void testUserPasswordCheck() {
        User u = new User("alice", "pass123");
        assertTrue(u.checkPassword("pass123"));   // correct password
        assertFalse(u.checkPassword("wrong"));    // incorrect password
    }

    @Test
    void testUserGetUsername() {
        User u = new User("bob", "mypw");
        assertEquals("bob", u.getUsername());
    }

    // ----------- REGISTERED USER TESTS -----------
    @Test
    void testAddScheduleToRegisteredUser() {
        RegisteredUser u = new RegisteredUser("john", "1234");
        u.addSchedule("Study", "10:00");

        ArrayList<Schedule> schedules = u.getSchedules(); // requires a getter
        assertEquals(1, schedules.size());
        assertEquals("Study", schedules.get(0).getActivity());
        assertEquals("10:00", schedules.get(0).getTime());
    }

    @Test
    void testRegisteredUserPassword() {
        RegisteredUser u = new RegisteredUser("sarah", "pw");
        assertTrue(u.checkPassword("pw"));
        assertFalse(u.checkPassword("oops"));
    }

    // ----------- SCHEDULE TESTS -----------
    @Test
    void testScheduleCreation() {
        Schedule s = new Schedule("Meeting", "14:30");
        assertEquals("Meeting", s.getActivity());
        assertEquals("14:30", s.getTime());
    }

    @Test
    void testScheduleReminderTime() {
        Schedule s = new Schedule("Lunch", "12:00");
        LocalTime checkTime = LocalTime.of(12, 0);

        assertTrue(s.isTime(checkTime));         // reminder should trigger
        assertFalse(s.isTime(LocalTime.of(13, 0))); // wrong time
    }
}
