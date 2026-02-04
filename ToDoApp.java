import java.util.ArrayList;
import java.util.Scanner;


public class ToDoApp {
    private static ArrayList<Task> tasks=new ArrayList<>();
    public static void main (String  []args){
     Scanner sc=new Scanner(System.in);
     int choice;
do{
    System.out.println("--------To-Do List-------");
    System.out.println("1. Add Task");
    System.out.println("2. View Task");
    System.out.println("3. Delete Task");
    System.out.println("4. Mark Task");
    System.out.println("5. Exit Program");
    System.out.println("Enter your choice:");

    choice=sc.nextInt();
    sc.nextLine();

    switch (choice){
        case 1-> addTask(sc);
        case 2-> viewTask();
        case 3-> deleteTask(sc);
        case 4-> markTaskDone(sc);
       // case 5-> exitProgram(sc);
        case 0-> System.out.println("Goodbye!");
        default->System.out.println("Invalid Choice");
       }
}
  while(choice!=0);
sc.close();
}
private static void addTask (Scanner sc){
    System.out.println("Enter Task");
    String description = sc.nextLine();
    tasks.add(new Task(description));
    System.out.println("Task added");
}
private static void viewTask(){
    if(tasks.isEmpty()){
        System.out.println("No Task Found");
    }
    else{
        for(int i=0;i<tasks.size();i++){
            System.out.println((i+1)+"."+tasks.get(i));
        }
    }
}
    private static void markTaskDone(Scanner sc){
        viewTask();
        if(tasks.isEmpty()) return;
        System.out.println("Enter Task number to mark as done");
        int taskNumber=sc.nextInt();
        sc.nextLine();
        if(taskNumber>0 && taskNumber<=tasks.size()){
            tasks.get(taskNumber-1).isDone=true;
            System.out.println("Task marked done succesfully");
        }
        else{
            System.out.println("Invalid Task Number");
        }
    }

private static void deleteTask(Scanner sc){
    viewTask();
    if(tasks.isEmpty())return;
    System.out.println("Enter task number to delete :");
    int taskNumber=sc.nextInt();
    sc.nextLine();
    if(taskNumber>0 && taskNumber<=tasks.size()){
        tasks.remove(taskNumber-1);
        }
    else{
        System.out.println("Invalid Task Number");
    }
}

}
