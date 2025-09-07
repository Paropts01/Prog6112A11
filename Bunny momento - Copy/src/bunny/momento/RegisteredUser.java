
package bunny.momento;

import java.util.ArrayList;
import java.time.LocalTime;

public class RegisteredUser extends User {
    private ArrayList<Schedule> schedule;

    public RegisteredUser(String username, String password) {
        super(username, password);
        schedule = new ArrayList<>();
    }

    public void addSchedule(String activity, String time) {
        schedule.add(new Schedule(activity, time));
    }

    public void viewSchedules() {
        if (schedule.isEmpty()) {
            System.out.println("No schedules found.");
            return;
        }
        System.out.println("Your Schedules:");
        for (Schedule s : schedule) {
            System.out.println("- " + s);
        }
    }

    public void checkReminders() {
        LocalTime now = LocalTime.now();
        for (Schedule s : schedule) {
            if (s.isTime(now)) {
                System.out.println("Reminder: " + s.getActivity() + " at " + s.getTime());
            }
        }
    }

    // Getter and Setter for schedules
    public ArrayList<Schedule> getSchedules() {
        return schedule;
    }

    public void setSchedules(ArrayList<Schedule> schedules) {
        this.schedule = schedules;
    }

    // Optional: remove schedule by index
    public boolean removeSchedule(int index) {
        if (index >= 0 && index < schedule.size()) {
            schedule.remove(index);
            return true;
        }
        return false;
    }
}