public class TaskBatch {
    private Task[] task;
    private int taskCount;

    public TaskBatch(){
        task = new Task[5];
        taskCount = 0;
    }
    public void addTask(Task t){
        if(taskCount<5){
            task[taskCount] = t;
            taskCount++;
        } else {
            System.out.println("Error: Batch already has 5 tasks. Cannot add more.");
        }
    }
    public int getTotalEnergyCost(){
        if ( taskCount == 0){
            System.out.println("Failure: No tasks in the batch.");
            return 0;
        }
        int sum = 0;
        for (int i = 0; i < taskCount; i++) {
            sum += task[i].getEnergyCost();
        }
        return  sum;
    }
    public Task[] getTasks(){
        if (taskCount == 0) {
            System.out.println("Failure: No tasks in the batch.");
            return null;
        }
        Task[] currentTask = new Task[taskCount];
        for (int i = 0; i < taskCount; i++) {
            currentTask[i] = task[i];
        }
        return currentTask;
    }
    public void printBatchInfo(){
        if (taskCount == 0) {
            System.out.println("No tasks in the batch.");
            return;
        }

        System.out.println(" Task Batch Info :");
        for (int i = 0; i < taskCount; i++) {
            System.out.println("Task Name: " + task[i].getTaskName());
            System.out.println("Energy Cost: " + task[i].getEnergyCost());
            System.out.println("-----------------------");
        }

    }
}
