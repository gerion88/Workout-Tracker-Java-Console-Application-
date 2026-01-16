import java.util.List;
import java.util.Scanner;

    public class Program {

        private Scanner scanner = new Scanner(System.in);
        private WorkoutService service = new WorkoutService();

        public void run(){
            while(true){
                printMenu();
                int choice = readInt("Choose option: ");
                WorkoutSession cur = service.getCurrent();

                switch (choice){
                    case 1:
                        String name = readNonEmptyString("Print name of workout: ");
                        int duration = readInt("Print duration (min): ");
                        service.startSession(name, duration);
                        System.out.println("Workout Started! ");
                        break;
                    case 2:
                        int value = readInt("Print value of calories: ");
                        service.addCalories(value);
                        System.out.println("Calories added");
                        break;
                    case 3:
                        int newDuration = readInt("Print duration (min): ");
                        service.setDuration(newDuration);
                        System.out.println("New Duration set up");
                        break;
                    case 4:
                        int addDuration = readInt("Print duration (min): ");
                        service.addDuration(addDuration);
                        System.out.println("Duration added");
                        break;
                    case 5:
                        if (cur == null){
                            System.out.println("No active workout");
                        } else if(cur.isCompleted()) {
                            System.out.println("Workout name: " + cur.getWorkoutName() +
                                    "\nCalories: " + cur.getCalories() +
                                    "\nDuration: " + cur.getDuration() +
                                    "\nWorkout status is completed ");
                        } else {
                            System.out.println("Workout name: " + cur.getWorkoutName() +
                                    "\nCalories: " + cur.getCalories() +
                                    "\nDuration: " + cur.getDuration() +
                                    "\nWorkout status is not completed ");
                        }
                        break;
                    case 6:
                        FinishResult result = service.requestFinish();
                        switch (result){
                            case NO_SESSION:
                                System.out.println("No active workout");
                                break;
                            case ALREADY_FINISHED:
                                System.out.println("Workout already finished");
                                break;
                            case NEED_CONFIRMATION:
                                System.out.println("Calories are 0. You still want to finish workout?");
                                String confirmation = readNonEmptyString("Type (yes / no): ");
                                if (confirmation.equalsIgnoreCase("yes")){
                                    service.confirmFinish(true);
                                    System.out.println("Workout finished!");
                                } else if (confirmation.equalsIgnoreCase("no")){
                                    service.confirmFinish(false);
                                    System.out.println("Canceled");
                                }
                                break;
                            case FINISHED:
                                System.out.println("Workout finished");
                                break;
                        }
                        break;
                    case 7:
                        List<WorkoutSession> history = service.getHistory();
                        if (history.isEmpty()){
                            System.out.println("No completed workouts");
                        } else {
                            System.out.println("--- HISTORY ---");
                            for (int i = 0; i < history.size(); i++){
                                WorkoutSession ws = history.get(i);
                                System.out.println(
                                        (i + 1) + ") Name: " + ws.getWorkoutName() +
                                        "| Duration: " + ws.getDuration() +
                                        "| Calories: " + ws.getCalories() +
                                        "| Status: completed");
                            }
                        }
                        break;
                    case 8:
                        System.out.println("Bye!");
                        return;
                    default:
                        System.out.println("Unknown option");
                }
            }
        }

        public void printMenu(){
                System.out.println("1. Start new workout");
                System.out.println("2. Add calories");
                System.out.println("3. Set new duration");
                System.out.println("4. Add duration");
                System.out.println("5. Show current workout");
                System.out.println("6. Finish workout");
                System.out.println("7. Show workout history");
                System.out.println("8. Exit");
        }

        public int readInt(String promt){
            while(true){
                System.out.print(promt);
                String input = scanner.nextLine();
                try {
                    return Integer.parseInt(input);
                } catch (NumberFormatException e ){
                    System.out.println("Please enter a valid number.");
                }
            }
        }

        public String readNonEmptyString(String promt){
            while(true){
                System.out.print(promt);
                String input = scanner.nextLine();
                if (!input.isBlank()){
                    return input;
                } else{
                    System.out.println("Input can not be empty");
                }
            }
        }



    public static void main(String[] args) {
            Program app = new Program();
            app.run();

    }
}
