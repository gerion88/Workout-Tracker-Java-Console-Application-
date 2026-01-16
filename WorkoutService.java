import java.util.ArrayList;
import java.util.List;

public class WorkoutService{

    private List<WorkoutSession> history = new ArrayList<>();
    private WorkoutSession current;

    public boolean hasActiveSession(){
        if (current != null){
            return true;
        }
        return false;
    }

    public boolean startSession (String name, int duration){
        if (current == null ) {
            current = new WorkoutSession(name, duration);
            return true;
        } else if (!current.isCompleted()) {
            return false;
        } else {
            current = new WorkoutSession(name, duration);
            return true;
        }
    }

    public boolean addCalories(int value){
        if (current == null){
            return false;
        } else if (current.isCompleted()) {
            return false;
        } else if (value <= 0 ) {
            return false;
        } else {
            current.addCalories(value);
            return true;
        }
    }

    public boolean setDuration(int duration){
        if (current == null){
            return false;
        } else if (current.isCompleted()) {
            return false;
        } else if (duration <= 0 ) {
            return false;
        } else {
            current.setWorkoutDuration(duration);
            return true;
        }
    }

    public boolean addDuration(int addDuration){
        if (current == null){
            return false;
        } else if (current.isCompleted()) {
            return false;
        } else if (addDuration <= 0 ) {
            return false;
        } else {
            int newDuration = current.getDuration();
            newDuration += addDuration;
            current.setWorkoutDuration(newDuration);
            return true;
        }
    }

    public FinishResult requestFinish(){
        if (current == null) {
            return FinishResult.NO_SESSION;
        } else if (current.isCompleted()) {
            return FinishResult.ALREADY_FINISHED;
        } else if (current.getCalories()== 0) {
            return FinishResult.NEED_CONFIRMATION;
        } else {
            current.finishWorkout();
            history.add(current);
            current = null;
        return FinishResult.FINISHED;
        }
    }
    public boolean confirmFinish (boolean confirm){
        if (current == null){
            return false;
        } else if (confirm == true ){
            current.finishWorkout();
            history.add(current);
            current = null;
            return true;
        } else {
            return false;
        }
    }
    public WorkoutSession getCurrent(){
        return current;
    }
    public List<WorkoutSession> getHistory() {
        return history;
    }
    }

















