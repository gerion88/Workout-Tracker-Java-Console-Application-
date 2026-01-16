import java.time.LocalDate;
import java.time.LocalDateTime;

public class WorkoutSession {
    private String name;
    private int duration;
    private int calories;
    private boolean completed;
    public WorkoutSession(String name, int duration){
        setWorkoutName(name);
        setWorkoutDuration(duration);
        this.calories = 0;
        this.completed = false;
    }
    public String getWorkoutName(){
        return name;
    }
    public void setWorkoutName(String name){
        if (name == null || name.length() < 3){
            throw new IllegalArgumentException("Enter the correct name");
        }
        this.name = name;
    }
    public int getDuration(){
        return duration;
    }
    public void setWorkoutDuration(int duration){
        if(completed){
            throw new IllegalArgumentException("Workout already completed");
        }if (duration <= 0){
            throw new IllegalArgumentException("Duration must be greater than 0");
        }
        this.duration = duration;
    }

    public int getCalories(){
        return calories;
    }

    public void addCalories(int value){
        if (completed){
            return;
        } if (value <=0){
            return;
        }
        this.calories += value;
    }
    public boolean isCompleted(){
        return completed;
    }

    public void finishWorkout(){
        completed = true;
    }

}
