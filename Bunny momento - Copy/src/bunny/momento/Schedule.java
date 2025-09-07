package bunny.momento;
import java.time.LocalTime;

public class Schedule 
{
   private String activity;
    private LocalTime time; 
    
    public Schedule(String activity, String time) {
        this.activity = activity;
        this.time = LocalTime.parse(time); // format "HH:MM"
    }
    
// Getter and Setter for activity
    public String getActivity() {
        return activity;
    }
    public void setActivity(String activity) {
        this.activity = activity;
    }

    // Getter and Setter for time
    public String getTime() {
        return time.toString();
    }
    public void setTime(String time) {
        this.time = LocalTime.parse(time);
    }

    // Check if it's the reminder time
    public boolean isTime(LocalTime now) {
        return now.getHour() == time.getHour() &&
               now.getMinute() == time.getMinute();
    }
    
    public String toString() {
        return activity + " at " + time;
    }
    
}
